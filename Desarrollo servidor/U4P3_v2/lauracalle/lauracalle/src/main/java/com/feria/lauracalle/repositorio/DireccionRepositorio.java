package com.feria.lauracalle.repositorio;

import com.feria.lauracalle.modelo.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;

//repositorio de las direcciones
public interface DireccionRepositorio extends JpaRepository<Direccion, Long> {

    //derived query, la uso antes de dar de alta la caseta para ver si esa direccion ya existe y lanzar la excepcion
    boolean existsByCalleAndNumero(String calle, Integer numero);
}