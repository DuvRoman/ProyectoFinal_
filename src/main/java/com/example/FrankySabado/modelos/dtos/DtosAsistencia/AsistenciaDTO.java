package com.example.FrankySabado.modelos.dtos.DtosAsistencia;

import com.example.FrankySabado.ayudas.EstadosAsistencia;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


import java.time.LocalDate;

public class AsistenciaDTO {

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;
    @NotNull(message = "El estado es obligatorio")
    @Size(min = 7, max = 10, message = "El estado debe ser 'presente' o 'ausente'")
    private EstadosAsistencia estado;
    @Size(max = 255, message = "Las observaciones no pueden superar los 255 caracteres")
    private String observacion;

    private Integer idEstudiante;

    private boolean justificada = false;

    public AsistenciaDTO() {
    }

    public AsistenciaDTO(LocalDate fecha, EstadosAsistencia estado, String observacion, Integer idEstudiante, boolean justificada) {
        this.fecha = fecha;
        this.estado = estado;
        this.observacion = observacion;
        this.idEstudiante = idEstudiante;
        this.justificada = justificada;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public EstadosAsistencia getEstado() {
        return estado;
    }

    public void setEstado(EstadosAsistencia estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Integer getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(Integer idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public boolean isJustificada() {
        return justificada;
    }

    public void setJustificada(boolean justificada) {
        this.justificada = justificada;
    }
}
