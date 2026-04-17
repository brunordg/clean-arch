package com.acme.cleanarch.core.usecases;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.enums.StatusAgendamento;
import com.acme.cleanarch.core.exceptions.ResourceNotFoundException;
import com.acme.cleanarch.core.gateway.AgendamentoGateway;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class BuscarAgendamentoPorIdUCTest {

    @Test
    void deveRetornarAgendamentoQuandoExistir() {
        AgendamentoGateway gateway = mock(AgendamentoGateway.class);
        BuscarAgendamentoPorIdUC useCase = new BuscarAgendamentoPorIdUC(gateway);
        Agendamento esperado = new Agendamento(
                1L,
                "Reuniao",
                "Planejamento",
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(1),
                StatusAgendamento.AGENDADO,
                "bruno",
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().minusHours(1)
        );

        when(gateway.buscarAgendamentoPorId(1L)).thenReturn(esperado);

        Agendamento resultado = useCase.execute(1L);

        assertEquals(esperado, resultado);
    }

    @Test
    void deveLancarNotFoundQuandoNaoExistir() {
        AgendamentoGateway gateway = mock(AgendamentoGateway.class);
        BuscarAgendamentoPorIdUC useCase = new BuscarAgendamentoPorIdUC(gateway);

        when(gateway.buscarAgendamentoPorId(1L)).thenReturn(null);

        assertThrows(ResourceNotFoundException.class, () -> useCase.execute(1L));
    }
}

