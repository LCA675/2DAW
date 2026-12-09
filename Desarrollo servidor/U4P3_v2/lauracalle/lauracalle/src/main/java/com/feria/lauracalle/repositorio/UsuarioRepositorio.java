package com.feria.lauracalle.repositorio;

import com.feria.lauracalle.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {

    // Derived Query: usuarios ordenados para el <select> del formulario de reseña.
    List<Usuario> findAllByOrderByNombreUsuarioAsc();

    // Derived Query: comprobar duplicados (nombreUsuario es unique en la entidad).
    boolean existsByNombreUsuario(String nombreUsuario);
}