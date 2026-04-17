package com.acme.cleanarch.core.usecases;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.exceptions.ResourceNotFoundException;
import com.acme.cleanarch.core.gateway.AgendamentoGateway;

public class BuscarAgendamentoPorIdUC {

    private final AgendamentoGateway agendamentoGateway;

    public BuscarAgendamentoPorIdUC(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }

    public Agendamento execute(Long id) {
        var agendamento = agendamentoGateway.buscarAgendamentoPorId(id);

        if (agendamento == null) {
            throw new ResourceNotFoundException("Agendamento nao encontrado para o ID: " + id);
        }

        return agendamento;
    }
}
