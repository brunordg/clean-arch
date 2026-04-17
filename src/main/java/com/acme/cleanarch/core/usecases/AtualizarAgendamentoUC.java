package com.acme.cleanarch.core.usecases;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.exceptions.ResourceNotFoundException;
import com.acme.cleanarch.core.gateway.AgendamentoGateway;
import com.acme.cleanarch.core.validator.AgendamentoValidator;

import java.time.LocalDateTime;

public class AtualizarAgendamentoUC {

    private final AgendamentoGateway agendamentoGateway;

    public AtualizarAgendamentoUC(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }

    public Agendamento execute(Agendamento agendamento) {
        var existente = agendamentoGateway.buscarAgendamentoPorId(agendamento.id());

        if (existente == null) {
            throw new ResourceNotFoundException("Agendamento nao encontrado para o ID: " + agendamento.id());
        }

        AgendamentoValidator.validarIntervalo(agendamento.dataInicio(), agendamento.dataFim());
        AgendamentoValidator.checarConflito(
                this.agendamentoGateway,
                agendamento.usuario(),
                agendamento.dataInicio(),
                agendamento.dataFim(),
                agendamento.id()
        );

        return agendamentoGateway.atualizarAgendamento(new Agendamento(
                existente.id(),
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio(),
                agendamento.dataFim(),
                agendamento.status(),
                agendamento.usuario(),
                agendamento.criadoEm(),
                LocalDateTime.now()
        ));
    }

}
