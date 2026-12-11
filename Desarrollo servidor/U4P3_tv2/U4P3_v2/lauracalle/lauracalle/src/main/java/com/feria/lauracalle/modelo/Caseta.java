package com.feria.lauracalle.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "caseta")
@Getter
@Setter
@NoArgsConstructor
public class Caseta {
    @Id
    //el strategy sirve para delegar la generacion de los ids automaticos a la bbdd
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Column(name = "descripcion", length = 300)
    private String descripcion;

    @Column(name = "foto", length = 300)
    private String foto;

    @Column(name = "metrosCuadrados", nullable = false)
    private BigDecimal metrosCuadrados;

    @Column(name = "fechaAlta", nullable = false)
    private LocalDate fechaAlta;

    @Column(name = "publica", nullable = false)
    private boolean publica;

    @Column(name = "numSocios", nullable = false)
    private int numSocios;

    //utilizo set antes que arraylist o list ya que es un tipo de listado que me prohibe añadir direcciones duplicadas, el problema que justo me da las direcciones
    @OneToMany(mappedBy = "caseta", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Direccion> direcciones = new HashSet<>();

    //funcion para poder añadir las direcciones a la lista
    public void anadirDireccion(Direccion direccion) {
        direcciones.add(direccion);
        direccion.setCaseta(this);
    }

    //no utilizo el borrado en cascada ya que una reseña solo esta relacionada con las casetas pero al borrar la reseña no influye en nada en los datos de la caseta excepto que tendra una reseña menos
    @OneToMany(mappedBy = "caseta")
    private Set<Resena> resenas = new HashSet<>();

}