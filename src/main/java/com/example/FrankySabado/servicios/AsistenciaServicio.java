package com.example.FrankySabado.servicios;


import com.example.FrankySabado.ayudas.EstadosAsistencia;
import com.example.FrankySabado.modelos.Asistencia;
import com.example.FrankySabado.modelos.Estudiante;
import com.example.FrankySabado.modelos.Grupo;
import com.example.FrankySabado.modelos.dtos.DtosAsistencia.AsistenciaDTO;
import com.example.FrankySabado.modelos.dtos.DtosAsistencia.AsistenciaDetalleDTO;
import com.example.FrankySabado.modelos.dtos.DtosAsistencia.ResumenAsistenciaGrupoDTO;
import com.example.FrankySabado.modelos.dtos.DtosAsistencia.ResumenAsistenciaMesDTO;
import com.example.FrankySabado.modelos.mapas.IMapaAsistencia;
import com.example.FrankySabado.repositorios.IAsistenciaRepositorio;
import com.example.FrankySabado.repositorios.IEstudianteRepositorio;
import com.example.FrankySabado.repositorios.IGrupoRepositorio;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class AsistenciaServicio {
    @Autowired
    private IAsistenciaRepositorio repositorio;

    @Autowired
    private IMapaAsistencia mapa;

    @Autowired
    private IEstudianteRepositorio estudianteRepositorio;

    @Autowired
    private IGrupoRepositorio grupoRepositorio;

    public AsistenciaDTO guardarAsistencia(Asistencia datosAsistencia) throws Exception {
        try {
            if (datosAsistencia.getFecha().isAfter(LocalDate.now())) {
                throw new Exception("No se puede registrar una asistencia con fecha futura.");
            }

            Optional<Asistencia> asistenciaExistente = this.repositorio
                    .findByEstudianteIdAndFecha(datosAsistencia.getEstudiante().getId(), datosAsistencia.getFecha());

            if (asistenciaExistente.isPresent()) {
                throw new Exception("El estudiante ya tiene una asistencia registrada para esta fecha.");
            }

            Asistencia nuevaAsistencia = this.repositorio.save(datosAsistencia);
            return this.mapa.convertirModeloADto(nuevaAsistencia);

        } catch (Exception error) {
            throw new Exception("Error al guardar asistencia: " + error.getMessage());
        }
    }



    public List<AsistenciaDTO> buscarTodasLasAsistencias() throws Exception {
        try {
            return this.mapa.convertirListaADto(this.repositorio.findAll());
        } catch (Exception error) {
            throw new Exception("Error" + error.getMessage());
        }
    }

    public AsistenciaDTO buscarAsistenciaPorId(Integer idAsistenciaABuscar) throws Exception {
        try {
            Optional<Asistencia> asistenciaEncontrada = this.repositorio.findById(idAsistenciaABuscar);
            if (asistenciaEncontrada.isPresent()) {
                return this.mapa.convertirModeloADto(asistenciaEncontrada.get());
            } else {
                throw new Exception("No Encontrada");
            }

        } catch (Exception error) {
            throw new Exception("Error" + error.getMessage());
        }

    }

    public List<AsistenciaDTO> buscarAsistenciaPorIdGrupo(Integer idGrupo) throws Exception {
        try {
            return this.mapa.convertirListaADto(this.repositorio.findByGrupo_Id(idGrupo));
        } catch (Exception error) {
            throw new Exception("Error" + error.getMessage());
        }

    }

    public List<AsistenciaDTO> buscarAsistenciaPorIdEstudiante(Integer idEstudiante) throws Exception {
        try {
            return this.mapa.convertirListaADto(this.repositorio.findByEstudianteId(idEstudiante));
        } catch (Exception error) {
            throw new Exception("Error" + error.getMessage());
        }
    }

    public List<AsistenciaDTO> buscarAsistenciaPorFecha(LocalDate fecha) throws Exception {
        try {
            return this.mapa.convertirListaADto(this.repositorio.findByFecha(fecha));
        } catch (Exception error) {
            throw new Exception("Error" + error.getMessage());
        }
    }
    public List<AsistenciaDTO> buscarAsistenciaPorIdGrupoYFecha(Integer idGrupo, LocalDate fecha) throws Exception {
        try {
            return this.mapa.convertirListaADto(this.repositorio.findByGrupo_IdAndFecha(idGrupo, fecha));
        } catch (Exception error) {
            throw new Exception("Error" + error.getMessage());
        }
    }

    public AsistenciaDTO actualizarEstadoAsistenciaPorId(Integer id, EstadosAsistencia nuevoEstado) throws Exception {
        try {
            Optional<Asistencia> asistenciaOptional = this.repositorio.findById(id);

            if (asistenciaOptional.isEmpty()) {
                throw new Exception("No se encontró la asistencia con el ID: " + id);
            }

            Asistencia asistencia = asistenciaOptional.get();

            asistencia.setEstado(nuevoEstado);

            Asistencia asistenciaActualizada = this.repositorio.save(asistencia);

            return this.mapa.convertirModeloADto(asistenciaActualizada);

        } catch (Exception error) {
            throw new Exception("Error al actualizar estado: " + error.getMessage());
        }
    }

    public List<AsistenciaDTO> guardarAsistenciasGrupales(Integer idGrupo, List<AsistenciaDTO> listaAsistencias) throws Exception {
        try {
            if (listaAsistencias == null || listaAsistencias.isEmpty()) {
                throw new Exception("La lista de asistencias está vacía.");
            }

            Grupo grupo = grupoRepositorio.findById(idGrupo)
                    .orElseThrow(() -> new Exception("El grupo con ID " + idGrupo + " no existe."));

            List<Asistencia> nuevasAsistencias = new ArrayList<>();

            for (AsistenciaDTO dto : listaAsistencias) {

                if (dto.getFecha().isAfter(LocalDate.now())) {
                    throw new Exception("No se puede registrar asistencia con fecha futura: " + dto.getFecha());
                }

                Optional<Asistencia> existente = repositorio
                        .findByEstudianteIdAndFecha(dto.getIdEstudiante(), dto.getFecha());
                if (existente.isPresent()) {
                    throw new Exception("El estudiante con ID " + dto.getIdEstudiante()
                            + " ya tiene asistencia registrada para " + dto.getFecha());
                }

                Estudiante estudiante = estudianteRepositorio.findById(dto.getIdEstudiante())
                        .orElseThrow(() -> new Exception("No se encontró el estudiante con ID " + dto.getIdEstudiante()));

                Asistencia asistencia = new Asistencia();
                asistencia.setFecha(dto.getFecha());
                asistencia.setEstado(dto.getEstado());
                asistencia.setObservacion(dto.getObservacion());
                asistencia.setGrupo(grupo);
                asistencia.setEstudiante(estudiante);

                nuevasAsistencias.add(asistencia);
            }

            List<Asistencia> guardadas = repositorio.saveAll(nuevasAsistencias);
            return mapa.convertirListaADto(guardadas);

        } catch (Exception error) {
            throw new Exception("Error al guardar asistencias grupales: " + error.getMessage());
        }
    }


   /* public List<ResumenAsistenciaMesDTO> obtenerResumenAsistenciaMensual() throws Exception {
        try {
            List<ResumenAsistenciaMesDTO> resumen = this.repositorio.obtenerResumenMensual();

            if (resumen.isEmpty()) {
                throw new Exception("No hay registros de asistencia para generar el resumen.");
            }

            return resumen;

        } catch (Exception error) {
            throw new Exception("Error al generar el resumen mensual: " + error.getMessage());
        }
    }*/

    public Double obtenerPorcentajeAsistencia(Integer idEstudiante) throws Exception {
        try {
            Long total = this.repositorio.contarTotalAsistenciasPorEstudiante(idEstudiante);
            if (total == 0) {
                throw new Exception("El estudiante no tiene registros de asistencia.");
            }

            Long presentes = this.repositorio.contarAsistenciasPresentesPorEstudiante(idEstudiante);

            double porcentaje = ((double) presentes / total) * 100;
            return Math.round(porcentaje * 100.0) / 100.0; // Redondea a 2 decimales
        } catch (Exception error) {
            throw new Exception("Error al calcular porcentaje: " + error.getMessage());
        }
    }

    public List<ResumenAsistenciaGrupoDTO> obtenerResumenPorGrupo(Integer idGrupo) throws Exception {
        try {
            // Buscar grupo y sus estudiantes
            var grupo = grupoRepositorio.findById(idGrupo)
                    .orElseThrow(() -> new Exception("Grupo no encontrado"));

            List<ResumenAsistenciaGrupoDTO> resumen = new ArrayList<>();

            for (var estudiante : grupo.getEstudiantes()) {
                Long total = repositorio.contarTotalAsistenciasPorEstudiante(estudiante.getId());
                if (total == 0) continue; // Si no tiene registros, lo omitimos

                Long presentes = repositorio.contarAsistenciasPresentesPorEstudiante(estudiante.getId());
                double porcentaje = ((double) presentes / total) * 100;
                porcentaje = Math.round(porcentaje * 100.0) / 100.0;

                String nombre = estudiante.getUsuario().getNombre();

                resumen.add(new ResumenAsistenciaGrupoDTO(nombre, porcentaje));
            }

            // Ordenar por menor porcentaje
            resumen.sort(Comparator.comparing(ResumenAsistenciaGrupoDTO::getPorcentajeAsistencia));

            return resumen;
        } catch (Exception e) {
            throw new Exception("Error al generar resumen por grupo: " + e.getMessage());
        }
    }

    public AsistenciaDTO actualizarObservacion(Integer idAsistencia, String nuevaObservacion) throws Exception {
        try {
            Optional<Asistencia> asistenciaOptional = this.repositorio.findById(idAsistencia);

            if (asistenciaOptional.isEmpty()) {
                throw new Exception("No se encontró la asistencia con ID " + idAsistencia);
            }

            Asistencia asistencia = asistenciaOptional.get();

            asistencia.setObservacion(nuevaObservacion);

            Asistencia asistenciaActualizada = this.repositorio.save(asistencia);

            return this.mapa.convertirModeloADto(asistenciaActualizada);
        } catch (Exception error) {
            throw new Exception("Error actualizando observación: " + error.getMessage());
        }
    }

    public void eliminarAsistenciaPorId(Integer id) throws Exception {
        try {
            Optional<Asistencia> asistenciaExistente = this.repositorio.findById(id);

            if (asistenciaExistente.isEmpty()) {
                throw new Exception("No se encontró ninguna asistencia con el ID: " + id);
            }

            this.repositorio.deleteById(id);

        } catch (Exception error) {
            throw new Exception("Error al eliminar asistencia: " + error.getMessage());
        }
    }


    public List<AsistenciaDetalleDTO> obtenerAsistenciasPorFecha(LocalDate fecha) throws Exception {
        try {
            List<Asistencia> asistencias = this.repositorio.findByFecha(fecha);

            if (asistencias.isEmpty()) {
                throw new Exception("No hay asistencias registradas para la fecha: " + fecha);
            }

            List<AsistenciaDetalleDTO> resultado = asistencias.stream()
                    .map(a -> new AsistenciaDetalleDTO(
                            a.getEstudiante().getUsuario().getNombre(),
                            a.getGrupo().getNombre(),   // Ajusta al nombre real del atributo
                            a.getEstado(),
                            a.getFecha(),
                            a.isJustificada()
                    ))
                    .sorted(Comparator.comparing(AsistenciaDetalleDTO::getNombreEstudiante))
                    .toList();

            return resultado;

        } catch (Exception error) {
            throw new Exception("Error al consultar asistencias por fecha: " + error.getMessage());
        }
    }

    public List<AsistenciaDetalleDTO> obtenerAsistenciasPorRangoDeFechas(LocalDate fechaInicio, LocalDate fechaFin) throws Exception {
        try {
            if (fechaInicio.isAfter(fechaFin)) {
                throw new Exception("La fecha de inicio no puede ser posterior a la fecha final.");
            }

            List<Asistencia> asistencias = this.repositorio.findByFechaBetween(fechaInicio, fechaFin);

            if (asistencias.isEmpty()) {
                throw new Exception("No hay asistencias registradas entre " + fechaInicio + " y " + fechaFin);
            }

            List<AsistenciaDetalleDTO> resultado = asistencias.stream()
                    .map(a -> new AsistenciaDetalleDTO(
                            a.getEstudiante().getUsuario().getNombre(),
                            a.getGrupo().getNombre(),
                            a.getEstado(),
                            a.getFecha(),
                            a.isJustificada()
                    ))
                    .sorted(Comparator.comparing(AsistenciaDetalleDTO::getFecha)
                            .thenComparing(AsistenciaDetalleDTO::getNombreEstudiante))
                    .toList();

            return resultado;

        } catch (Exception error) {
            throw new Exception("Error al consultar asistencias por rango: " + error.getMessage());
        }
    }

    public AsistenciaDTO actualizarJustificacion(Integer id, boolean justificada) throws Exception {
        try {
            Optional<Asistencia> asistenciaOptional = this.repositorio.findById(id);

            if (asistenciaOptional.isEmpty()) {
                throw new Exception("No se encontró la asistencia con ID: " + id);
            }

            Asistencia asistencia = asistenciaOptional.get();

            if (asistencia.getEstado() != EstadosAsistencia.No_asistio) {
                throw new Exception("Solo se pueden justificar las inasistencias.");
            }

            asistencia.setJustificada(justificada);

            Asistencia actualizada = this.repositorio.save(asistencia);

            return this.mapa.convertirModeloADto(actualizada);

        } catch (Exception error) {
            throw new Exception("Error al actualizar justificación: " + error.getMessage());
        }
    }

    public List<AsistenciaDTO> generarAsistenciaAutomatica(Integer idGrupo, LocalDate fecha) throws Exception {
        try {
            // 1️⃣ Validar que la fecha no sea un día no hábil
            DayOfWeek dia = fecha.getDayOfWeek();
            if (dia == DayOfWeek.SATURDAY || dia == DayOfWeek.SUNDAY) {
                throw new Exception("No se pueden generar asistencias automáticas en fines de semana.");
            }

            // 2️⃣ Buscar el grupo por ID
            Grupo grupo = grupoRepositorio.findById(idGrupo)
                    .orElseThrow(() -> new Exception("No se encontró el grupo con ID: " + idGrupo));

            List<AsistenciaDTO> nuevasAsistencias = new ArrayList<>();

            // 3️⃣ Recorrer los estudiantes del grupo
            for (Estudiante estudiante : grupo.getEstudiantes()) {

                boolean yaExiste = repositorio.existsByEstudianteIdAndFecha(estudiante.getId(), fecha);

                if (!yaExiste) {
                    Asistencia nueva = new Asistencia();
                    nueva.setFecha(fecha);
                    nueva.setEstado(EstadosAsistencia.No_asistio);
                    nueva.setJustificada(false);
                    nueva.setObservacion("Generada automáticamente");
                    nueva.setEstudiante(estudiante);
                    nueva.setGrupo(grupo); //

                    Asistencia guardada = this.repositorio.save(nueva);
                    nuevasAsistencias.add(this.mapa.convertirModeloADto(guardada));
                }
            }

            return nuevasAsistencias;

        } catch (Exception error) {
            throw new Exception("Error al generar asistencias automáticas: " + error.getMessage());
        }
    }


}



