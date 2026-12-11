package com.feria.lauracalle.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;


import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class NuevaCasetaFormulario {
    //calles del recinto, las uso en el @Pattern y en el controlador para el <select>
    public static final String CALLES = "Antonio Bienvenida|Pascual Márquez|Juan Belmonte|Joselito el Gallo|" +
            "Rafael el Gallo|Gitanillo de Triana|Costillares|" +
            "Pepe Luis Vázquez|Manolo Vázquez|Curro Romero|" +
            "Ignacio Sánchez Mejías|Bombita|Chicuelo|Pepe Hillo|Espartero";

    //podremos seleccionar solo una de las opciones que nos muestra el Pattern y no puede estar en blanco
    @NotBlank(message = "Escribe la calle donde se situa la caseta.")
    @Pattern(regexp = CALLES,
            message = "Seleccione una de las calles disponibles.")
    private String calle;
    //introduciremos el numero de la caseta y no puede ser nulo y el minimo es 1 y el maximo 600
    @NotNull(message = "Escriba el numero donde se situa la caseta.")
    @Min(value = 1, message = "Tiene que empezar en el 1 como minimo, no puede ser negativo.")
    @Max(value = 600, message = "El numero de la caseta no puede superar el numero 600.")
    private Integer numeroCalle;
    //introduciremos el numero de socios que tiene la caseta, como minimo habra 1 y como maximo 500, no puede ser nulo
    @NotNull(message = "Escriba el numero de socios de la caseta.")
    @Min(value = 1, message = "Tiene que haber el minimo de 1 socio.")
    @Max(value = 500, message = "Los socios no pueden superar el numero de 500 socios")
    private Long numSocios;
    //introduciremos el nombre de la caseta que tendra como maximo 100 caracteres y no puede estar en blanco
    @NotBlank(message = "Escriba el nombre de la caseta.")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres.")
    private String nombre;
    //la descripcion no es obligatoria y como maximo podra tener 300 caracteres
    @Size(max = 300, message = "La descripción no puede ser más larga que 300 caracteres")
    private String descripcion;
    //aqui podremos poner una url para tener una foto de la caseta, no puede ser mas larga de 300 caracteres y no es obligatoria
    @Size(max = 300, message = "La url de la foto no puede ser más larga que 300 caracteres")
    private String foto;
    //aqui podremos escribir los metros cuadrados que tiene la caseta, no puede ser nulo, el minimo son 20 y solo puede usar 3 cifras y 2 decimales
    @NotNull(message = "Escriba los metros cuadrados de la caseta.")
    @DecimalMin(value = "20.0", message = "Los metros cuadrados no pueden ser menos que 20.0 por normativa.")
    @Digits(integer = 3, fraction = 2, message = "Use hasta 3 cifras enteras y 2 decimales.")
    private BigDecimal metrosCuadrados;
    //aqui podremos poner la fecha en la que se dio de alta la caseta y no puede ser nula
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @NotNull(message = "Indica la fecha de alta.")
    private LocalDate fechaAlta;

//un booleano para saber si es publica o privada, esta en false porque la mayoria son privadas
    private boolean publica = false;
}


