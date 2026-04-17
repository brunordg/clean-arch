package com.acme.cleanarch.infrastructure.mapper;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.infrastructure.dto.AgendamentoUpdateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;

@Mapper(config = MapStructCentralConfig.class, imports = LocalDateTime.class)
public interface AgendamentoUpdateRequestMapper {


    @Mapping(target = "id", expression = "java(agendamento.id())")
    @Mapping(target = "titulo", expression = "java(agendamentoUpdateRequest.titulo() != null ? agendamentoUpdateRequest.titulo() : agendamento.titulo())")
    @Mapping(target = "descricao", expression = "java(agendamentoUpdateRequest.descricao() != null ? agendamentoUpdateRequest.descricao() : agendamento.descricao())")
    @Mapping(target = "dataInicio", expression = "java(agendamentoUpdateRequest.dataInicio() != null ? agendamentoUpdateRequest.dataInicio() : agendamento.dataInicio())")
    @Mapping(target = "dataFim", expression = "java(agendamentoUpdateRequest.dataFim() != null ? agendamentoUpdateRequest.dataFim() : agendamento.dataFim())")
    @Mapping(target = "status", expression = "java(agendamento.status())")
    @Mapping(target = "usuario", expression = "java(agendamento.usuario())")
    @Mapping(target = "criadoEm", expression = "java(agendamento.criadoEm())")
    @Mapping(target = "atualizadoEm", expression = "java(LocalDateTime.now())")
    Agendamento toDomain(Agendamento agendamento, AgendamentoUpdateRequest agendamentoUpdateRequest);


}
