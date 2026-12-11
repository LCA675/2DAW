package com.feria.lauracalle.repositorio;

import com.feria.lauracalle.dto.ResenaListadoDto;
import com.feria.lauracalle.modelo.EstadoResena;
import com.feria.lauracalle.modelo.Resena;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

//repositorio de las reseñas, la entidad principal
public interface ResenaRepositorio extends JpaRepository<Resena, Long> {

    @Query(value = """
            SELECT new com.feria.lauracalle.dto.ResenaListadoDto(
                r.id, r.mensaje, r.estrellas, r.fechaPublicacion, r.estado,
                c.nombre, u.nombreUsuario)
            FROM Resena r
            JOIN r.caseta c
            JOIN r.usuario u
            WHERE (:texto IS NULL OR LOWER(r.mensaje) LIKE LOWER(CONCAT('%', :texto, '%')))
              AND (:idCaseta IS NULL OR c.id = :idCaseta)
              AND (:estado IS NULL OR r.estado = :estado)
            """,
            countQuery = """
                    SELECT COUNT(r)
                    FROM Resena r
                    WHERE (:texto IS NULL OR LOWER(r.mensaje) LIKE LOWER(CONCAT('%', :texto, '%')))
                      AND (:idCaseta IS NULL OR r.caseta.id = :idCaseta)
                      AND (:estado IS NULL OR r.estado = :estado)
                    """)
    Page<ResenaListadoDto> buscarConFiltros(@Param("texto") String texto,
                                            @Param("idCaseta") Long idCaseta,
                                            @Param("estado") EstadoResena estado,
                                            Pageable pageable);
}
