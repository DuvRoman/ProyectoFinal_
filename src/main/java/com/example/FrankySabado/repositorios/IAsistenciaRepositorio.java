package com.example.FrankySabado.repositorios;
import com.example.FrankySabado.modelos.dtos.DtosAsistencia.AsistenciaDetalleDTO;
import com.example.FrankySabado.modelos.dtos.DtosAsistencia.ResumenAsistenciaGrupoDTO;
import com.example.FrankySabado.modelos.Asistencia;
import com.example.FrankySabado.modelos.dtos.DtosAsistencia.ResumenAsistenciaMesDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IAsistenciaRepositorio extends JpaRepository<Asistencia,Integer> {

    List<Asistencia> findByGrupo_Id(Integer id );
    List<Asistencia> findByEstudianteId(Integer id );
    List<Asistencia> findByFecha(LocalDate fecha );
    List<Asistencia> findByGrupo_IdAndFecha(Integer idGrupo, LocalDate fecha);
    Optional<Asistencia> findByEstudianteIdAndFecha(Integer idEstudiante, LocalDate fecha);
    List<Asistencia> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);
    boolean existsByEstudianteIdAndFecha(Integer estudianteId, LocalDate fecha);


    /*@Query(value = """
    SELECT new com.example.FrankySabado.modelos.dtos.DtosAsistencia.ResumenAsistenciaMesDTO(
        FUNCTION('DATE_FORMAT', a.fecha, '%Y-%m'),
        a.estudiante.id,
        a.estudiante.usuario.nombre,
        SUM(CASE WHEN a.estado = 'Asistio' THEN 1 ELSE 0 END),
        SUM(CASE WHEN a.estado = 'No_asistio' THEN 1 ELSE 0 END),
        SUM(CASE WHEN a.estado = 'Llego_tarde' THEN 1 ELSE 0 END)
    )
    FROM Asistencia a
    GROUP BY FUNCTION('DATE_FORMAT', a.fecha, '%Y-%m'), a.estudiante.id, a.estudiante.usuario.nombre
""")
    List<ResumenAsistenciaMesDTO> obtenerResumenMensual();*/

    @Query("""
    SELECT COUNT(a)
    FROM Asistencia a
    WHERE a.estudiante.id = :idEstudiante
""")
    Long contarTotalAsistenciasPorEstudiante(Integer idEstudiante);

    @Query("""
    SELECT COUNT(a)
    FROM Asistencia a
    WHERE a.estudiante.id = :idEstudiante AND a.estado = 'Asistio'
""")
    Long contarAsistenciasPresentesPorEstudiante(Integer idEstudiante);


}
