package com.acme.cleanarch.core.usecases;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.enums.StatusAgendamento;
import com.acme.cleanarch.core.exceptions.BusinessConflictException;
import com.acme.cleanarch.core.exceptions.ResourceNotFoundException;
import com.acme.cleanarch.core.gateway.AgendamentoGateway;

import java.time.LocalDateTime;

public class CancelarAgendamentoUC {

    private final AgendamentoGateway agendamentoGateway;

    public CancelarAgendamentoUC(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }

    public Agendamento execute(Long id) {
        var agendamento = agendamentoGateway.buscarAgendamentoPorId(id);

        if (agendamento == null) {
            throw new ResourceNotFoundException("Agendamento nao encontrado para o ID: " + id);
        }

        if (agendamento.status() == StatusAgendamento.CANCELADO) {
            throw new BusinessConflictException("Agendamento ja esta cancelado para o ID: " + id);
        }

        var atualizado = new Agendamento(
                agendamento.id(),
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio(),
                agendamento.dataFim(),
                StatusAgendamento.CANCELADO,
                agendamento.usuario(),
                agendamento.criadoEm(),
                LocalDateTime.now()
        );

        return agendamentoGateway.atualizarAgendamento(atualizado);
    }
}
