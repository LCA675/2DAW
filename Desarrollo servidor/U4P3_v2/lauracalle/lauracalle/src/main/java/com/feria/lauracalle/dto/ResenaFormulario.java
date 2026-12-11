package com.feria.lauracalle.dto;

import com.feria.lauracalle.modelo.EstadoResena;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

//DTO de entrada para el formulario de alta y edicion de reseñas
//el formulario nunca trabaja con la entidad Resena, solo con este objeto
//las relaciones van como ids (idCaseta, idUsuario) que salen de los <select>
@Getter
@Setter
@NoArgsConstructor
public class ResenaFormulario {

    //el mensaje es obligatorio y como maximo 250 caracteres (igual que la columna)
    @NotBlank(message = "Escribe el mensaje de la reseña.")
    @Size(max = 250, message = "El mensaje no puede superar los 250 caracteres.")
    private String mensaje;

    //puntuacion de 1 a 5 estrellas
    @NotNull(message = "Indica las estrellas.")
    @Min(value = 1, message = "Mínimo 1 estrella.")
    @Max(value = 5, message = "Máximo 5 estrellas.")
    private Integer estrellas;

    //no se puede poner una fecha futura
    @NotNull(message = "Indica la fecha.")
    @PastOrPresent(message = "La fecha no puede ser futura.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaPublicacion;

    //id de la caseta elegida en el <select> (relacion N:1 con Caseta)
    @NotNull(message = "Elige la caseta.")
    private Long idCaseta;

    //id del usuario elegido en el <select> (relacion N:1 con Usuario)
    @NotNull(message = "Elige el usuario.")
    private Long idUsuario;

    //las reseñas nuevas empiezan como PENDIENTE
    @NotNull(message = "Elige el estado.")
    private EstadoResena estado = EstadoResena.PENDIENTE;
}