package com.acme.cleanarch.core.gateway;

import com.acme.cleanarch.core.entities.Agendamento;

public interface AgendamentoCriadoPublisher {

    void publicarAgendamentoCriado(Agendamento agendamento) throws RuntimeException;
}

