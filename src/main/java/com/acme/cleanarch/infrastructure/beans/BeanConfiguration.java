package com.acme.cleanarch.infrastructure.beans;

import com.acme.cleanarch.core.gateway.AgendamentoCriadoPublisher;
import com.acme.cleanarch.core.gateway.AgendamentoGateway;
import com.acme.cleanarch.core.usecases.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CriarAgendamentoUC criarAgendamentoUC(AgendamentoGateway agendamentoGateway,
                                                 AgendamentoCriadoPublisher agendamentoCriadoPublisher) {
        return new CriarAgendamentoUC(agendamentoGateway, agendamentoCriadoPublisher);
    }

    @Bean
    public BuscarAgendamentoPorIdUC criarBuscarAgendamentoPorIdUC(AgendamentoGateway agendamentoGateway) {
        return new BuscarAgendamentoPorIdUC(agendamentoGateway);
    }

    @Bean
    public AtualizarAgendamentoUC criarAtualizarAgendamentoUC(AgendamentoGateway agendamentoGateway) {
        return new AtualizarAgendamentoUC(agendamentoGateway);
    }

    @Bean
    public CancelarAgendamentoUC criarCancelarAgendamentoUC(AgendamentoGateway agendamentoGateway) {
        return new CancelarAgendamentoUC(agendamentoGateway);
    }

    @Bean
    public ConcluirAgendamentoUC criarConcluirAgendamentoUC(AgendamentoGateway agendamentoGateway) {
        return new ConcluirAgendamentoUC(agendamentoGateway);
    }
}
