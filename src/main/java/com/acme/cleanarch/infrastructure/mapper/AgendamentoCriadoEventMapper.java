package com.acme.cleanarch.infrastructure.mapper;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.infrastructure.dto.AgendamentoCriadoEventDTO;
import org.mapstruct.Mapper;

@Mapper(config = MapStructCentralConfig.class)
public interface AgendamentoCriadoEventMapper {

    default AgendamentoCriadoEventDTO toDTO(Agendamento agendamento) {
        return new AgendamentoCriadoEventDTO(
                agendamento.id(),
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio() == null ? null : agendamento.dataInicio().toString(),
                agendamento.dataFim() == null ? null : agendamento.dataFim().toString(),
                agendamento.status() == null ? null : agendamento.status().name(),
                agendamento.usuario(),
                agendamento.criadoEm() == null ? null : agendamento.criadoEm().toString(),
                agendamento.atualizadoEm() == null ? null : agendamento.atualizadoEm().toString()
        );
    }
}

