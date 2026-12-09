package com.feria.lauracalle.dto;

public record CasetaResumenDto(
        Long id,
        String nombre,
        String calle,      // calle de su primera dirección
        Integer numero,    // número más bajo de su primera dirección
        Long numResenas    // cuántas reseñas (hijos) tiene
) {
}