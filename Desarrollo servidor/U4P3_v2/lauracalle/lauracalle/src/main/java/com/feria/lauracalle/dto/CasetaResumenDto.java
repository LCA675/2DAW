package com.feria.lauracalle.dto;


public record CasetaResumenDto(
        Long id,
        String nombre,
        String calle,
        Integer numero,
        Long numResenas    //cuantas reseñas (hijos) tiene
) {
}