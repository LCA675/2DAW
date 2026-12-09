package com.feria.lauracalle.servicio;

import com.feria.lauracalle.dto.CasetaResumenDto;
import com.feria.lauracalle.dto.NuevaCasetaFormulario;
import com.feria.lauracalle.excepcion.CasetaDuplicadaException;
import com.feria.lauracalle.excepcion.RecursoNoEncontradoException;
import com.feria.lauracalle.modelo.Caseta;
import com.feria.lauracalle.modelo.Direccion;
import com.feria.lauracalle.repositorio.CasetaRepositorio;
import com.feria.lauracalle.repositorio.DireccionRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true) // por defecto, todos los métodos solo leen
public class CasetaService {

    private final CasetaRepositorio casetaRepositorio;
    private final DireccionRepositorio direccionRepositorio;

    // Inyección de dependencias por constructor (sin @Autowired y sin new)
    public CasetaService(CasetaRepositorio casetaRepositorio,
                         DireccionRepositorio direccionRepositorio) {
        this.casetaRepositorio = casetaRepositorio;
        this.direccionRepositorio = direccionRepositorio;
    }

    // Listado para la vista de gestión de casetas: una fila por caseta,
    // ordenada por dirección y con el número de reseñas (una sola SELECT).
    public List<CasetaResumenDto> listarResumen() {
        return casetaRepositorio.listarResumenOrdenadoPorDireccion();
    }

    // Opciones del <select> de casetas (formulario de reseña y filtro del listado)
    public List<Caseta> listarParaSelector() {
        return casetaRepositorio.findAllByOrderByNombreAsc();
    }

    // Carga individual por id: si no existe, lanza la excepción que acaba en 404
    public Caseta buscarPorId(Long id) {
        return casetaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe ninguna caseta con id " + id + "."));
    }

    // Alta de una caseta nueva con su dirección inicial.
    // Si se guarda bien, el controlador hace POST/Redirect/GET.
    @Transactional
    public Caseta registrar(NuevaCasetaFormulario formulario) {
        String calle = formulario.getCalle();
        Integer numero = formulario.getNumeroCalle();

        // Regla de negocio: no puede haber dos casetas en la misma calle y número
        if (direccionRepositorio.existsByCalleAndNumero(calle, numero)) {
            throw new CasetaDuplicadaException(
                    "Ya existe una caseta en " + calle + ", número " + numero + ".");
        }

        Caseta caseta = new Caseta();
        caseta.setNombre(formulario.getNombre().trim());
        caseta.setDescripcion(vacioANull(formulario.getDescripcion()));
        caseta.setFoto(vacioANull(formulario.getFoto()));
        caseta.setNumSocios(formulario.getNumSocios().intValue()); // en la entidad es int
        caseta.setMetrosCuadrados(formulario.getMetrosCuadrados());
        caseta.setFechaAlta(formulario.getFechaAlta());
        caseta.setPublica(formulario.isPublica());

        Direccion direccion = new Direccion();
        direccion.setCalle(calle);
        direccion.setNumero(numero);
        // anadirDireccion enlaza los dos lados de la relación (caseta <-> direccion)
        caseta.anadirDireccion(direccion);

        // Con CascadeType.ALL en direcciones, al guardar la caseta también se inserta su dirección
        return casetaRepositorio.save(caseta);
    }

    @Transactional
    public void borrar(Long id) {
        Caseta caseta = buscarPorId(id); // 404 si no existe
        casetaRepositorio.delete(caseta);
        casetaRepositorio.flush();
    }

    private String vacioANull(String texto) {
        return (texto == null || texto.isBlank()) ? null : texto.trim();
    }
}