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

//servicio de las casetas
@Service
@Transactional(readOnly = true)
public class CasetaService {

    private final CasetaRepositorio casetaRepositorio;
    private final DireccionRepositorio direccionRepositorio;

    //inyeccion por el constructor
    public CasetaService(CasetaRepositorio casetaRepositorio, DireccionRepositorio direccionRepositorio) {
        this.casetaRepositorio = casetaRepositorio;
        this.direccionRepositorio = direccionRepositorio;
    }

    //listamos ordenados por la direccion
    public List<CasetaResumenDto> listarResumen() {
        return casetaRepositorio.listarResumenOrdenadoPorDireccion();
    }

    //listamos por el nombre
    public List<Caseta> listarParaSelector() {
        return casetaRepositorio.findAllByOrderByNombreAsc();
    }


    //operacion de transaccion para poder registrar una caseta nueva
    @Transactional
    public void registrar(NuevaCasetaFormulario f) {
        //excepcion controlada para que no se pueda escribir una caseta nueva con una direccion ya existente
        if (direccionRepositorio.existsByCalleAndNumero(f.getCalle(), f.getNumeroCalle())) {
            throw new CasetaDuplicadaException("Ya existe una caseta en " + f.getCalle() + ", " + f.getNumeroCalle() + ".");
        }
        Caseta c = new Caseta();
        c.setNombre(f.getNombre().trim());
        c.setDescripcion(f.getDescripcion());
        c.setFoto(f.getFoto());
        c.setNumSocios(f.getNumSocios().intValue());
        c.setMetrosCuadrados(f.getMetrosCuadrados());
        c.setFechaAlta(f.getFechaAlta());
        c.setPublica(f.isPublica());

        Direccion d = new Direccion();
        d.setCalle(f.getCalle());
        d.setNumero(f.getNumeroCalle());
        c.anadirDireccion(d);

        casetaRepositorio.save(c);
    }

    //operacion de transaccion para poder eliminar las casetas
    //en caso de que no exista la caseta que se quiere borrar salta la excepcion 404
    @Transactional
    public void borrar(Long id) {
        casetaRepositorio.delete(casetaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la caseta " + id + ".")));
        casetaRepositorio.flush(); //fuerza el DELETE aqui para que el error salte dentro del metodo
    }
}