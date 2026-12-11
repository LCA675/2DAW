package com.feria.lauracalle.repositorio;

import com.feria.lauracalle.dto.CasetaResumenDto;
import com.feria.lauracalle.modelo.Caseta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

//repositorio de las casetas
public interface CasetaRepositorio extends JpaRepository<Caseta, Long> {

    List<Caseta> findAllByOrderByNombreAsc();

    @Query("""
            SELECT new com.feria.lauracalle.dto.CasetaResumenDto(
                c.id, c.nombre, MIN(d.calle), MIN(d.numero), COUNT(DISTINCT r.id))
            FROM Caseta c
            LEFT JOIN c.direcciones d
            LEFT JOIN c.resenas r
            GROUP BY c.id, c.nombre
            ORDER BY MIN(d.calle) ASC, MIN(d.numero) ASC
            """)
    List<CasetaResumenDto> listarResumenOrdenadoPorDireccion();
}
