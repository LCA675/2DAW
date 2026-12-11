package com.feria.lauracalle.controlador;

import com.feria.lauracalle.dto.NuevaCasetaFormulario;
import com.feria.lauracalle.dto.ResenaFormulario;
import com.feria.lauracalle.excepcion.CasetaDuplicadaException;
import com.feria.lauracalle.modelo.EstadoResena;
import com.feria.lauracalle.servicio.CasetaService;
import com.feria.lauracalle.servicio.ResenaService;
import com.feria.lauracalle.servicio.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

//controlador de la aplicacion, toda la aplicacion es una sola pagina (recintoFerial.html) con
//las casetas, la tabla de reseñas y los formularios
//aqui solo recibo las peticiones, llamo a los servicios y preparo el Model (separacion de capas)
//por ejemplo el controlador no decide si una caseta esta duplicada ni toca la bbdd,
//llama a casetaService.registrar() y si el servicio lanza CasetaDuplicadaException solo la
//convierte en un mensaje de error del formulario
@Controller
public class RecintoControlador {

    //calles del recinto para las opciones del <select> del alta de caseta
    private static final List<String> CALLES = List.of(NuevaCasetaFormulario.CALLES.split("\\|"));

    //parametros del listado que se mantienen en la URL al volver de un POST
    private static final List<String> PARAMETROS_LISTADO =
            List.of("page", "size", "sort", "texto", "idCaseta", "estado");

    //pagina por defecto cuando tengo que volver a pintar la pagina despues de un error de validacion
    private static final Pageable PAGINA_POR_DEFECTO =
            PageRequest.of(0, 8, Sort.by(Sort.Direction.DESC, "fechaPublicacion"));

    private final CasetaService casetaService;
    private final ResenaService resenaService;
    private final UsuarioService usuarioService;

    //inyeccion de dependencias por constructor
    public RecintoControlador(CasetaService casetaService, ResenaService resenaService,
                              UsuarioService usuarioService) {
        this.casetaService = casetaService;
        this.resenaService = resenaService;
        this.usuarioService = usuarioService;
    }


    //con @PageableDefault si no llega page/size/sort en la URL salen 8 reseñas, las mas recientes primero
    @GetMapping("/")
    public String inicio(@RequestParam(required = false) String texto,
                         @RequestParam(required = false) Long idCaseta,
                         @RequestParam(required = false) EstadoResena estado,
                         @PageableDefault(size = 8, sort = "fechaPublicacion", direction = Sort.Direction.DESC)
                         Pageable pageable,
                         Model model) {
        prepararPagina(model, texto, idCaseta, estado, pageable);
        return "recintoFerial";
    }


    //alta de una reseña (POST/Redirect/GET)
    @PostMapping("/resenas")
    public String crearResena(@Valid @ModelAttribute("resena") ResenaFormulario formulario,
                              BindingResult resultado, Model model, RedirectAttributes redirect) {
        if (resultado.hasErrors()) {
            //vuelvo a pintar la pagina con los datos que se habian escrito y los <select> cargados otra vez
            prepararPagina(model, null, null, null, PAGINA_POR_DEFECTO);
            return "recintoFerial";
        }
        resenaService.crear(formulario);
        redirect.addFlashAttribute("mensajeExito", "Reseña guardada.");
        return "redirect:/";
    }

    //editar: es la misma pagina pero con el formulario relleno, si el id no existe da 404
    @GetMapping("/resenas/{id}/editar")
    public String editarResena(@PathVariable Long id, Model model) {
        model.addAttribute("resena", resenaService.obtenerParaEditar(id));
        model.addAttribute("idEditando", id);
        prepararPagina(model, null, null, null, PAGINA_POR_DEFECTO);
        return "recintoFerial";
    }

    @PostMapping("/resenas/{id}/editar")
    public String actualizarResena(@PathVariable Long id,
                                   @Valid @ModelAttribute("resena") ResenaFormulario formulario,
                                   BindingResult resultado, Model model, RedirectAttributes redirect) {
        if (resultado.hasErrors()) {
            model.addAttribute("idEditando", id);
            prepararPagina(model, null, null, null, PAGINA_POR_DEFECTO);
            return "recintoFerial";
        }
        resenaService.actualizar(id, formulario);
        redirect.addFlashAttribute("mensajeExito", "Reseña actualizada.");
        return "redirect:/";
    }

    //accion rapida para cambiar el estado (publicar / ocultar), la hace el servicio con @Transactional
    @PostMapping("/resenas/{id}/estado")
    public String cambiarEstado(@PathVariable Long id, @RequestParam EstadoResena nuevoEstado,
                                @RequestParam Map<String, String> parametros, RedirectAttributes redirect) {
        resenaService.cambiarEstado(id, nuevoEstado);
        redirect.addFlashAttribute("mensajeExito", "Reseña marcada como " + nuevoEstado + ".");
        conservarFiltros(parametros, redirect);
        return "redirect:/";
    }

    //borrado seguro, siempre por POST
    @PostMapping("/resenas/{id}/borrar")
    public String borrarResena(@PathVariable Long id, @RequestParam Map<String, String> parametros,
                               RedirectAttributes redirect) {
        resenaService.borrar(id);
        redirect.addFlashAttribute("mensajeExito", "Reseña eliminada.");
        conservarFiltros(parametros, redirect);
        return "redirect:/";
    }


    @PostMapping("/casetas")
    public String crearCaseta(@Valid @ModelAttribute("nuevaCaseta") NuevaCasetaFormulario formulario,
                              BindingResult resultado, Model model, RedirectAttributes redirect) {
        if (!resultado.hasErrors()) {
            try {
                casetaService.registrar(formulario);
                redirect.addFlashAttribute("mensajeExito", "Caseta añadida al recinto. ¡Olé!");
                return "redirect:/";
            } catch (CasetaDuplicadaException e) {
                resultado.rejectValue("numeroCalle", "duplicada", e.getMessage());
            }
        }
        //si hay errores de validacion o la caseta esta duplicada vuelvo a pintar la pagina con los datos escritos
        prepararPagina(model, null, null, null, PAGINA_POR_DEFECTO);
        return "recintoFerial";
    }

    //si la caseta tiene reseñas el servicio provoca DataIntegrityViolationException, que no se
    //captura aqui sino en ManejadorGlobalExcepciones (@ControllerAdvice) y sale la vista 409
    @PostMapping("/casetas/{id}/borrar")
    public String borrarCaseta(@PathVariable Long id, RedirectAttributes redirect) {
        casetaService.borrar(id);
        redirect.addFlashAttribute("mensajeExito", "Caseta eliminada del recinto.");
        return "redirect:/";
    }


    //prepara todo lo que necesita la pagina, lo uso en el GET y cuando falla una validacion
    //(hay que volver a cargar los <select>), los formularios solo se crean vacios si no vienen ya
    //en el Model (si vienen son los datos que escribio el usuario o la reseña que se esta editando)
    private void prepararPagina(Model model, String texto, Long idCaseta, EstadoResena estado, Pageable pageable) {
        //casetas con su numero de reseñas (entidad padre)
        model.addAttribute("casetas", casetaService.listarResumen());

        //listado paginado de las reseñas (Page<DTO>) y los filtros que hay puestos
        model.addAttribute("pagina", resenaService.buscar(texto, idCaseta, estado, pageable));
        model.addAttribute("texto", texto);
        model.addAttribute("idCaseta", idCaseta);
        model.addAttribute("estado", estado);

        //orden actual, para marcar la columna por la que se ordena y hacer los enlaces
        Sort.Order orden = pageable.getSort().stream().findFirst()
                .orElse(Sort.Order.desc("fechaPublicacion"));
        model.addAttribute("campoOrden", orden.getProperty());
        model.addAttribute("dirOrden", orden.isAscending() ? "asc" : "desc");

        //opciones de los <select> que saco de la bbdd
        model.addAttribute("casetasSelector", casetaService.listarParaSelector());
        model.addAttribute("usuarios", usuarioService.listarParaSelector());
        model.addAttribute("estados", EstadoResena.values());
        model.addAttribute("calles", CALLES);

        //formularios
        if (!model.containsAttribute("resena")) {
            ResenaFormulario nueva = new ResenaFormulario();
            nueva.setFechaPublicacion(LocalDate.now());
            nueva.setIdCaseta(idCaseta); //si se esta viendo una caseta ya viene elegida
            model.addAttribute("resena", nueva);
        }
        if (!model.containsAttribute("nuevaCaseta")) {
            model.addAttribute("nuevaCaseta", new NuevaCasetaFormulario());
        }
    }

    //copia en la URL del redirect los parametros del listado que llegan en los campos ocultos
    private void conservarFiltros(Map<String, String> parametros, RedirectAttributes redirect) {
        for (String nombre : PARAMETROS_LISTADO) {
            String valor = parametros.get(nombre);
            if (valor != null && !valor.isBlank()) {
                redirect.addAttribute(nombre, valor);
            }
        }
    }
}
