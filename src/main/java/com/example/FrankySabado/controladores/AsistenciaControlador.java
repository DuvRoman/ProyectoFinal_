package com.example.FrankySabado.controladores;

import com.example.FrankySabado.ayudas.EstadosAsistencia;
import com.example.FrankySabado.modelos.Asistencia;
import com.example.FrankySabado.modelos.dtos.DtosAsistencia.AsistenciaDTO;
import com.example.FrankySabado.servicios.AsistenciaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/asistencia")
public class AsistenciaControlador {

    @Autowired
    AsistenciaServicio servicio;

    @PostMapping("/asistencias")
    public ResponseEntity<?> activarPeticionGuardarAsistencia(@RequestBody Asistencia asistencia) {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.servicio.guardarAsistencia(asistencia));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> activarPeticionBuscarPorId(@PathVariable Integer id){
        try{
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarAsistenciaPorId(id));
        }catch(Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
    @GetMapping("/{idGrupo}/{fecha}")
    public ResponseEntity<?> activarPeticionBuscarPorIdGrupoYFecha(@PathVariable Integer idGrupo, @PathVariable @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate fecha){
        try{
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarAsistenciaPorIdGrupoYFecha(idGrupo, fecha));
        }catch(Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<?> activarPeticionActualizarEstadoAsistencia(
            @PathVariable Integer id,
            @RequestBody EstadosAsistencia nuevoEstado) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.actualizarEstadoAsistenciaPorId(id, nuevoEstado));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @PostMapping("/grupo/{idGrupo}")
    public ResponseEntity<?> activarPeticionGuardarAsistenciasGrupales(
            @PathVariable Integer idGrupo,
            @RequestBody List<AsistenciaDTO> listaAsistencias) {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.servicio.guardarAsistenciasGrupales(idGrupo, listaAsistencias));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

  /*  @GetMapping("/resumen/mensual")
    public ResponseEntity<?> activarPeticionObtenerResumenMensual() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.obtenerResumenAsistenciaMensual());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }*/

    @GetMapping("/porcentaje/{idEstudiante}")
    public ResponseEntity<?> activarPeticionObtenerPorcentajeAsistencia(@PathVariable Integer idEstudiante) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.obtenerPorcentajeAsistencia(idEstudiante));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @GetMapping("/resumen/{idGrupo}")
    public ResponseEntity<?> activarPeticionObtenerResumenPorGrupo(@PathVariable Integer idGrupo) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.obtenerResumenPorGrupo(idGrupo));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @PutMapping("/{id}/observacion")
    public ResponseEntity<AsistenciaDTO> activarPeticionActualizarObservacion(
            @PathVariable Integer id,
            @RequestParam(required = false) String observacion) {
        try {
            AsistenciaDTO asistenciaActualizada = this.servicio.actualizarObservacion(id, observacion);
            return ResponseEntity.ok(asistenciaActualizada);
        } catch (Exception error) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> activarPeticionEliminarAsistencia(@PathVariable Integer id) {
        try {
            this.servicio.eliminarAsistenciaPorId(id);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("Asistencia con ID " + id + " eliminada correctamente.");
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @GetMapping("/fecha/{fecha}")
    public ResponseEntity<?> activarPeticionObtenerAsistenciasPorFecha(@PathVariable LocalDate fecha) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.obtenerAsistenciasPorFecha(fecha));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @GetMapping("/rango")
    public ResponseEntity<?> activarPeticionObtenerAsistenciasPorRango(
            @RequestParam LocalDate fechaInicio,
            @RequestParam LocalDate fechaFin) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.obtenerAsistenciasPorRangoDeFechas(fechaInicio, fechaFin));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @PutMapping("/{id}/justificar")
    public ResponseEntity<?> activarPeticionJustificarInasistencia(
            @PathVariable Integer id,
            @RequestParam boolean justificada) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.actualizarJustificacion(id, justificada));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    @DeleteMapping("/asistencias/auto/{idGrupo}")
    public ResponseEntity<?> generarAsistenciasPorGrupo(
            @PathVariable Integer idGrupo,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {

        try {
            List<AsistenciaDTO> asistencias = servicio.generarAsistenciaAutomatica(idGrupo, fecha);
            return ResponseEntity.ok(asistencias);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


}
