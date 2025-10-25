package com.example.FrankySabado.modelos.dtos.DtosAsistencia;

public class ResumenAsistenciaMesDTO {

    private String mes;
    private Integer idEstudiante;
    private String nombreEstudiante;
    private Long totalAsistencias;
    private Long totalFaltas;
    private Long totalTardanzas;

    public ResumenAsistenciaMesDTO() {
    }

    public ResumenAsistenciaMesDTO(String mes, Integer idEstudiante, String nombreEstudiante, Long totalAsistencias, Long totalFaltas, Long totalTardanzas) {
        this.mes = mes;
        this.idEstudiante = idEstudiante;
        this.nombreEstudiante = nombreEstudiante;
        this.totalAsistencias = totalAsistencias;
        this.totalFaltas = totalFaltas;
        this.totalTardanzas = totalTardanzas;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public Integer getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(Integer idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public Long getTotalAsistencias() {
        return totalAsistencias;
    }

    public void setTotalAsistencias(Long totalAsistencias) {
        this.totalAsistencias = totalAsistencias;
    }

    public Long getTotalFaltas() {
        return totalFaltas;
    }

    public void setTotalFaltas(Long totalFaltas) {
        this.totalFaltas = totalFaltas;
    }

    public Long getTotalTardanzas() {
        return totalTardanzas;
    }

    public void setTotalTardanzas(Long totalTardanzas) {
        this.totalTardanzas = totalTardanzas;
    }
}
