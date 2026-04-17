package com.acme.cleanarch.core.usecases;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.enums.StatusAgendamento;
import com.acme.cleanarch.core.exceptions.BusinessConflictException;
import com.acme.cleanarch.core.exceptions.ResourceNotFoundException;
import com.acme.cleanarch.core.gateway.AgendamentoGateway;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ConcluirAgendamentoUCTest {

    @Test
    void deveConcluirAgendamentoQuandoValido() {
        AgendamentoGateway gateway = mock(AgendamentoGateway.class);
        ConcluirAgendamentoUC useCase = new ConcluirAgendamentoUC(gateway);
        Agendamento agendado = agendamento(StatusAgendamento.AGENDADO);

        when(gateway.buscarAgendamentoPorId(1L)).thenReturn(agendado);
        when(gateway.atualizarAgendamento(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Agendamento resultado = useCase.execute(1L);

        assertEquals(StatusAgendamento.CONCLUIDO, resultado.status());
        verify(gateway).atualizarAgendamento(any());
    }

    @Test
    void deveLancarNotFoundQuandoNaoExistir() {
        AgendamentoGateway gateway = mock(AgendamentoGateway.class);
        ConcluirAgendamentoUC useCase = new ConcluirAgendamentoUC(gateway);

        when(gateway.buscarAgendamentoPorId(1L)).thenReturn(null);

        assertThrows(ResourceNotFoundException.class, () -> useCase.execute(1L));
        verify(gateway, never()).atualizarAgendamento(any());
    }

    @Test
    void deveLancarConflitoQuandoJaConcluido() {
        AgendamentoGateway gateway = mock(AgendamentoGateway.class);
        ConcluirAgendamentoUC useCase = new ConcluirAgendamentoUC(gateway);

        when(gateway.buscarAgendamentoPorId(1L)).thenReturn(agendamento(StatusAgendamento.CONCLUIDO));

        assertThrows(BusinessConflictException.class, () -> useCase.execute(1L));
        verify(gateway, never()).atualizarAgendamento(any());
    }

    private Agendamento agendamento(StatusAgendamento status) {
        return new Agendamento(
                1L,
                "Reuniao",
                "Planejamento",
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(1),
                status,
                "bruno",
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().minusHours(1)
        );
    }
}

