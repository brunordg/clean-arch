package com.acme.cleanarch.infrastructure.mapper;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.infrastructure.persistence.entity.AgendamentoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapStructCentralConfig.class)
public interface AgendamentoEntityMapper {

    @Mapping(target = "criadoEm", ignore = true)
    @Mapping(target = "atualizadoEm", ignore = true)
    AgendamentoEntity toEntity(Agendamento agendamento);

    Agendamento toDomain(AgendamentoEntity agendamentoEntity);
}
