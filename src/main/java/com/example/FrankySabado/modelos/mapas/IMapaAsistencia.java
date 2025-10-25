package com.example.FrankySabado.modelos.mapas;

import com.example.FrankySabado.modelos.Asistencia;
import com.example.FrankySabado.modelos.dtos.DtosAsistencia.AsistenciaDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaAsistencia {

    AsistenciaDTO convertirModeloADto(Asistencia asistencia);

    List<AsistenciaDTO> convertirListaADto(List<Asistencia> list);
}


