package com.feria.lauracalle.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Table(name = "resena")
@Getter
@Setter
@NoArgsConstructor
public class Resena {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "mensaje", length = 250, nullable = false)
    private String mensaje;

    @Column(name = "fechaPublicacion", nullable = false)
    private LocalDate fechaPublicacion;

    @Column(name = "estrellas", nullable = false)
    private Integer estrellas;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "caseta", nullable = false)
    private Caseta caseta;

    @Column(name = "estado", nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoResena estado;

}
