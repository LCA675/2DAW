package com.feria.lauracalle.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
//utilizo el uniqueconstraint para solucionar mi problema de la bbdd, hago una tabla para direcciones y pongo que no puede haber una dupla con el mismo numero y calle porque entonces se están ducplicando datos
//este problema surge al haber en la feria de sevilla casetas que pueden ser más de 1 numero por ej: Antonio bienvenida 40-42-44
@Table(name = "direccion", uniqueConstraints = @UniqueConstraint(name = "no_repetir_casetas_en_varias_direcciones", columnNames = {"calle", "numero"}))
@Getter
@Setter
@NoArgsConstructor
public class Direccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDireccion;

    @Column(name = "calle", length = 40, nullable = false)
    private String calle;

    @Column(name = "numero",nullable = false)
    private Integer numero;

    //Con el many to one indicamos que una caseta puede tener 1 o más direcciones
    //fetch lazy para no traer los datos de la caseta a no ser que sean necesarios
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "caseta", nullable = false)
    private Caseta caseta;
}
