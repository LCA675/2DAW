package com.feria.lauracalle.repositorio;

import com.feria.lauracalle.modelo.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DireccionRepositorio extends JpaRepository<Direccion, Long> {
    boolean existsByCalleAndNumero(String calle, Integer numero);
}