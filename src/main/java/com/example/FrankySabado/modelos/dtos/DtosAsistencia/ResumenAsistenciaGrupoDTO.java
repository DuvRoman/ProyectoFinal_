package com.example.FrankySabado.modelos.dtos.DtosAsistencia;

public class ResumenAsistenciaGrupoDTO {

        private String nombreEstudiante;
        private Double porcentajeAsistencia;

        public ResumenAsistenciaGrupoDTO() {}

        public ResumenAsistenciaGrupoDTO(String nombreEstudiante, Double porcentajeAsistencia) {
            this.nombreEstudiante = nombreEstudiante;
            this.porcentajeAsistencia = porcentajeAsistencia;
        }

        public String getNombreEstudiante() {
            return nombreEstudiante;
        }

        public void setNombreEstudiante(String nombreEstudiante) {
            this.nombreEstudiante = nombreEstudiante;
        }

        public Double getPorcentajeAsistencia() {
            return porcentajeAsistencia;
        }

        public void setPorcentajeAsistencia(Double porcentajeAsistencia) {
            this.porcentajeAsistencia = porcentajeAsistencia;
        }
    }


