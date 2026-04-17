package com.acme.cleanarch.infrastructure.gateway;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.gateway.AgendamentoGateway;
import com.acme.cleanarch.infrastructure.mapper.AgendamentoEntityMapper;
import com.acme.cleanarch.infrastructure.persistence.repository.AgendamentoRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AgendamentoRepositoryGateway implements AgendamentoGateway {

    private final AgendamentoRepository agendamentoRepository;

    private final AgendamentoEntityMapper agendamentoEntityMapper;

    public AgendamentoRepositoryGateway(AgendamentoRepository agendamentoRepository, AgendamentoEntityMapper agendamentoEntityMapper) {
        this.agendamentoRepository = agendamentoRepository;
        this.agendamentoEntityMapper = agendamentoEntityMapper;
    }

    @Override
    public Agendamento criarAgendamento(Agendamento agendamento) {
        var result = this.agendamentoRepository.save(agendamentoEntityMapper.toEntity(agendamento));

        return agendamentoEntityMapper.toDomain(result);
    }

    @Override
    public Agendamento buscarAgendamentoPorId(Long id) {
        return agendamentoRepository.findById(id)
                .map(agendamentoEntityMapper::toDomain)
                .orElse(null);
    }

    @Override
    public Agendamento atualizarAgendamento(Agendamento agendamento) {
        var result = agendamentoRepository.save(agendamentoEntityMapper.toEntity(agendamento));

        return agendamentoEntityMapper.toDomain(result);
    }

    @Override
    public boolean existsConflito(String usuario, LocalDateTime dataInicio, LocalDateTime dataFim, Long ignoreId) {
        return this.agendamentoRepository.existsConflito(usuario, dataInicio, dataFim, ignoreId);
    }

}

