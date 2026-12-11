package com.feria.lauracalle.servicio;

import com.feria.lauracalle.dto.ResenaFormulario;
import com.feria.lauracalle.dto.ResenaListadoDto;
import com.feria.lauracalle.excepcion.RecursoNoEncontradoException;
import com.feria.lauracalle.modelo.EstadoResena;
import com.feria.lauracalle.modelo.Resena;
import com.feria.lauracalle.repositorio.CasetaRepositorio;
import com.feria.lauracalle.repositorio.ResenaRepositorio;
import com.feria.lauracalle.repositorio.UsuarioRepositorio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional(readOnly = true)
public class ResenaService {

    private final ResenaRepositorio resenaRepositorio;
    private final CasetaRepositorio casetaRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;

    //inyeccion de dependencias por constructor
    public ResenaService(ResenaRepositorio resenaRepositorio, CasetaRepositorio casetaRepositorio,
                         UsuarioRepositorio usuarioRepositorio) {
        this.resenaRepositorio = resenaRepositorio;
        this.casetaRepositorio = casetaRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    //buscamos las reseñas que haya segun los filtros y la paginacion
    public Page<ResenaListadoDto> buscar(String texto, Long idCaseta, EstadoResena estado, Pageable pageable) {
        return resenaRepositorio.buscarConFiltros(texto == null || texto.isBlank() ? null : texto.trim(),
                idCaseta, estado, pageable);
    }

    //cargamos la reseña con el formulario para que podamos editarla
    public ResenaFormulario obtenerParaEditar(Long id) {
        Resena r = buscarPorId(id);
        ResenaFormulario f = new ResenaFormulario();
        f.setMensaje(r.getMensaje());
        f.setEstrellas(r.getEstrellas());
        f.setFechaPublicacion(r.getFechaPublicacion());
        f.setEstado(r.getEstado());
        f.setIdCaseta(r.getCaseta().getId());
        f.setIdUsuario(r.getUsuario().getId());
        return f;
    }

    //creamos y guardamos una reseña nueva
    @Transactional
    public void crear(ResenaFormulario f) {
        Resena r = new Resena();
        copiar(f, r);
        resenaRepositorio.save(r);
    }

    //guardaremos los cambios que tenga la reseña
    @Transactional
    public void actualizar(Long id, ResenaFormulario f) {
        copiar(f, buscarPorId(id));
    }

    //podremos cambiar el estado de las reseñas (publicar y ocultar)
    @Transactional
    public void cambiarEstado(Long id, EstadoResena nuevoEstado) {
        buscarPorId(id).setEstado(nuevoEstado);
    }

    //borramos una reseña
    @Transactional
    public void borrar(Long id) {
        resenaRepositorio.delete(buscarPorId(id));
    }

    //buscamos una reseña segun su id y en caso de que no la encuentre lanzara la excepcion 404
    private Resena buscarPorId(Long id) {
        return resenaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la reseña " + id + "."));
    }


    private void copiar(ResenaFormulario f, Resena r) {
        r.setMensaje(f.getMensaje().trim());
        r.setEstrellas(f.getEstrellas());
        r.setFechaPublicacion(f.getFechaPublicacion());
        r.setEstado(f.getEstado());
        r.setCaseta(casetaRepositorio.findById(f.getIdCaseta())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la caseta " + f.getIdCaseta() + ".")));
        r.setUsuario(usuarioRepositorio.findById(f.getIdUsuario())
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el usuario " + f.getIdUsuario() + ".")));
    }
}