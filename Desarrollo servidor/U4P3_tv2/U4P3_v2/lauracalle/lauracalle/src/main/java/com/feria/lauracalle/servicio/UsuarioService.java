package com.feria.lauracalle.servicio;

import com.feria.lauracalle.modelo.Usuario;
import com.feria.lauracalle.repositorio.UsuarioRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

//servicio de los usuarios
@Service
@Transactional(readOnly = true)
public class UsuarioService {

    private final UsuarioRepositorio usuarioRepositorio;

    //inyeccion de dependencias por el constructor
    public UsuarioService(UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    //listado de los usuarios ordenados
    public List<Usuario> listarParaSelector() {
        return usuarioRepositorio.findAllByOrderByNombreUsuarioAsc();
    }
}