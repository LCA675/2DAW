package com.feria.lauracalle.dto;

import com.feria.lauracalle.modelo.EstadoResena;

import java.time.LocalDate;

public record ResenaListadoDto(
        Long id,
        String mensaje,
        Integer estrellas,
        LocalDate fechaPublicacion,
        EstadoResena estado,
        Long idCaseta,
        String nombreCaseta,
        String nombreUsuario
) {
}