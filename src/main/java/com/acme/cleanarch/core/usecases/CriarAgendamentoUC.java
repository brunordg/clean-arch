package com.acme.cleanarch.core.usecases;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.gateway.AgendamentoCriadoPublisher;
import com.acme.cleanarch.core.gateway.AgendamentoGateway;
import com.acme.cleanarch.core.validator.AgendamentoValidator;

public class CriarAgendamentoUC {

    private final AgendamentoGateway agendamentoGateway;

    private final AgendamentoCriadoPublisher agendamentoCriadoPublisher;

    public CriarAgendamentoUC(AgendamentoGateway agendamentoGateway,
                              AgendamentoCriadoPublisher agendamentoCriadoPublisher) {
        this.agendamentoGateway = agendamentoGateway;
        this.agendamentoCriadoPublisher = agendamentoCriadoPublisher;
    }

    public Agendamento execute(Agendamento agendamento) {
        AgendamentoValidator.validarIntervalo(agendamento.dataInicio(), agendamento.dataFim());
        AgendamentoValidator.checarConflito(
                this.agendamentoGateway,
                agendamento.usuario(),
                agendamento.dataInicio(),
                agendamento.dataFim(),
                null
        );

        Agendamento criado = agendamentoGateway.criarAgendamento(agendamento);

        agendamentoCriadoPublisher.publicarAgendamentoCriado(criado);

        return criado;
    }
}
