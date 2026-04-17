package com.acme.cleanarch.core.usecases;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.enums.StatusAgendamento;
import com.acme.cleanarch.core.exceptions.BusinessConflictException;
import com.acme.cleanarch.core.exceptions.BusinessValidationException;
import com.acme.cleanarch.core.gateway.AgendamentoCriadoPublisher;
import com.acme.cleanarch.core.gateway.AgendamentoGateway;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class CriarAgendamentoUCTest {

    @Test
    void deveCriarAgendamentoQuandoValido() {
        AgendamentoGateway gateway = mock(AgendamentoGateway.class);
        AgendamentoCriadoPublisher publisher = mock(AgendamentoCriadoPublisher.class);
        CriarAgendamentoUC useCase = new CriarAgendamentoUC(gateway, publisher);
        Agendamento entrada = agendamentoBase(null, LocalDateTime.now(), LocalDateTime.now().plusHours(1));

        when(gateway.existsConflito(anyString(), any(), any(), isNull())).thenReturn(false);
        when(gateway.criarAgendamento(entrada)).thenReturn(entrada);

        Agendamento resultado = useCase.execute(entrada);

        assertEquals(entrada, resultado);
        verify(gateway).existsConflito(entrada.usuario(), entrada.dataInicio(), entrada.dataFim(), null);
        verify(gateway).criarAgendamento(entrada);
        verify(publisher).publicarAgendamentoCriado(entrada);
    }

    @Test
    void deveFalharQuandoIntervaloInvalido() {
        AgendamentoGateway gateway = mock(AgendamentoGateway.class);
        AgendamentoCriadoPublisher publisher = mock(AgendamentoCriadoPublisher.class);
        CriarAgendamentoUC useCase = new CriarAgendamentoUC(gateway, publisher);
        Agendamento entrada = agendamentoBase(null, LocalDateTime.now().plusHours(1), LocalDateTime.now());

        assertThrows(BusinessValidationException.class, () -> useCase.execute(entrada));
        verify(gateway, never()).criarAgendamento(any());
        verify(publisher, never()).publicarAgendamentoCriado(any());
    }

    @Test
    void deveFalharQuandoExisteConflito() {
        AgendamentoGateway gateway = mock(AgendamentoGateway.class);
        AgendamentoCriadoPublisher publisher = mock(AgendamentoCriadoPublisher.class);
        CriarAgendamentoUC useCase = new CriarAgendamentoUC(gateway, publisher);
        Agendamento entrada = agendamentoBase(null, LocalDateTime.now(), LocalDateTime.now().plusHours(1));

        when(gateway.existsConflito(anyString(), any(), any(), isNull())).thenReturn(true);

        assertThrows(BusinessConflictException.class, () -> useCase.execute(entrada));
        verify(gateway, never()).criarAgendamento(any());
        verify(publisher, never()).publicarAgendamentoCriado(any());
    }

    private Agendamento agendamentoBase(Long id, LocalDateTime inicio, LocalDateTime fim) {
        return new Agendamento(
                id,
                "Reuniao",
                "Planejamento",
                inicio,
                fim,
                StatusAgendamento.AGENDADO,
                "bruno",
                LocalDateTime.now().minusDays(1),
                LocalDateTime.now().minusHours(1)
        );
    }
}

