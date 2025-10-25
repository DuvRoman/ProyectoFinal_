package com.example.FrankySabado.modelos.dtos.DtosAsistencia;

import com.example.FrankySabado.ayudas.EstadosAsistencia;

import java.time.LocalDate;

public class AsistenciaDetalleDTO {
    private String nombreEstudiante;
    private String nombreGrupo;
    private EstadosAsistencia estado;
    private LocalDate fecha;
    private boolean justificada = false;

    public AsistenciaDetalleDTO() {
    }

    public AsistenciaDetalleDTO(String nombreEstudiante, String nombreGrupo, EstadosAsistencia estado, LocalDate fecha, boolean justificada) {
        this.nombreEstudiante = nombreEstudiante;
        this.nombreGrupo = nombreGrupo;
        this.estado = estado;
        this.fecha = fecha;
        this.justificada = justificada;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getNombreGrupo() {
        return nombreGrupo;
    }

    public void setNombreGrupo(String nombreGrupo) {
        this.nombreGrupo = nombreGrupo;
    }

    public EstadosAsistencia getEstado() {
        return estado;
    }

    public void setEstado(EstadosAsistencia estado) {
        this.estado = estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public boolean isJustificada() {
        return justificada;
    }

    public void setJustificada(boolean justificada) {
        this.justificada = justificada;
    }
}
