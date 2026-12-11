package com.feria.lauracalle.repositorio;

import com.feria.lauracalle.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//repositorio de los usuarios
public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {

    //derived query: usuarios ordenados por nombre para el <select> del formulario de reseña
    List<Usuario> findAllByOrderByNombreUsuarioAsc();
}