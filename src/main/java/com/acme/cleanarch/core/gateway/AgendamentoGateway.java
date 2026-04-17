package com.acme.cleanarch.core.gateway;

import com.acme.cleanarch.core.entities.Agendamento;

import java.time.LocalDateTime;

public interface AgendamentoGateway {

    Agendamento criarAgendamento(Agendamento agendamento);

    Agendamento buscarAgendamentoPorId(Long id);

    Agendamento atualizarAgendamento(Agendamento agendamento);

    boolean existsConflito(String usuario, LocalDateTime dataInicio, LocalDateTime dataFim, Long ignoreId);
}
