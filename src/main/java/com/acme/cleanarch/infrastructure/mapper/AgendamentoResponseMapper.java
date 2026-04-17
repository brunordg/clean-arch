package com.acme.cleanarch.infrastructure.mapper;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.infrastructure.dto.AgendamentoResponse;
import org.mapstruct.Mapper;

@Mapper(config = MapStructCentralConfig.class)
public interface AgendamentoResponseMapper {

    AgendamentoResponse toDTO(Agendamento agendamento);

    Agendamento toDomain(AgendamentoResponse agendamentoResponse);
}
