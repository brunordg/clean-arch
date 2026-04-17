package com.acme.cleanarch.infrastructure.mapper;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.enums.StatusAgendamento;
import com.acme.cleanarch.infrastructure.dto.AgendamentoCreateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;

@Mapper(config = MapStructCentralConfig.class, imports = {StatusAgendamento.class, LocalDateTime.class})
public interface AgendamentoCreateMapper {

    AgendamentoCreateRequest toDTO(Agendamento agendamento);

    @Mapping(target = "id", expression = "java(null)")
    @Mapping(target = "status", expression = "java(StatusAgendamento.AGENDADO)")
    @Mapping(target = "criadoEm", expression = "java(LocalDateTime.now())")
    @Mapping(target = "atualizadoEm", expression = "java(LocalDateTime.now())")
    Agendamento toDomain(AgendamentoCreateRequest dto);
}
