package com.feria.lauracalle.controlador;

import com.feria.lauracalle.dto.NuevaCasetaFormulario;
import com.feria.lauracalle.excepcion.CasetaDuplicadaException;
import com.feria.lauracalle.servicio.CasetaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;


@Controller
public class CasetaControlador {


    private static final List<String> CALLES = List.of(
            "Antonio Bienvenida", "Pascual Márquez", "Juan Belmonte", "Joselito el Gallo",
            "Rafael el Gallo", "Gitanillo de Triana", "Costillares",
            "Pepe Luis Vázquez", "Manolo Vázquez", "Curro Romero",
            "Ignacio Sánchez Mejías", "Bombita", "Chicuelo", "Pepe Hillo", "Espartero");

    private final CasetaService casetaService;


    public CasetaControlador(CasetaService casetaService) {
        this.casetaService = casetaService;
    }


    @GetMapping("/")
    public String inicio() {
        return "redirect:/casetas";
    }


    @GetMapping("/casetas")
    public String mostrarRecinto(Model model) {
        prepararPagina(model, new NuevaCasetaFormulario());
        return "recintoFerial";
    }


    @PostMapping("/casetas")
    public String registrarCaseta(
            @Valid @ModelAttribute("nuevaCaseta") NuevaCasetaFormulario formulario,
            BindingResult resultado,
            Model model,
            RedirectAttributes redirectAttributes) {


        if (resultado.hasErrors()) {
            prepararPagina(model, formulario);
            return "recintoFerial";
        }

        try {
            casetaService.registrar(formulario);
        } catch (CasetaDuplicadaException e) {
            resultado.rejectValue("numeroCalle", "duplicada", e.getMessage());
            prepararPagina(model, formulario);
            return "recintoFerial";
        }

        redirectAttributes.addFlashAttribute("mensajeExito", "Caseta añadida al recinto. ¡Ole!");
        return "redirect:/casetas";
    }

    @PostMapping("/casetas/{id}/borrar")
    public String borrarCaseta(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        casetaService.borrar(id);
        redirectAttributes.addFlashAttribute("mensajeExito", "Caseta eliminada del recinto.");
        return "redirect:/casetas";
    }


    private void prepararPagina(Model model, NuevaCasetaFormulario formulario) {
        model.addAttribute("casetas", casetaService.listarResumen());
        model.addAttribute("nuevaCaseta", formulario);
        model.addAttribute("calles", CALLES);
    }
}