package com.acme.cleanarch.infrastructure.gateway;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.gateway.AgendamentoCriadoPublisher;
import com.acme.cleanarch.infrastructure.dto.AgendamentoCriadoEventDTO;
import com.acme.cleanarch.infrastructure.mapper.AgendamentoCriadoEventMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Component
public class KafkaAgendamentoCriadoPublisherGateway implements AgendamentoCriadoPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final AgendamentoCriadoEventMapper agendamentoCriadoEventMapper;

    private final ObjectMapper objectMapper;

    private final String topic;

    public KafkaAgendamentoCriadoPublisherGateway(KafkaTemplate<String, String> kafkaTemplate,
                                                  AgendamentoCriadoEventMapper agendamentoCriadoEventMapper,
                                                  ObjectMapper objectMapper,
                                                  @Value("${app.kafka.topics.agendamento-criado}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.agendamentoCriadoEventMapper = agendamentoCriadoEventMapper;
        this.objectMapper = objectMapper;
        this.topic = topic;
    }


    @Override
    public void publicarAgendamentoCriado(Agendamento agendamento) throws RuntimeException {
        try {
            var eventDTO = agendamentoCriadoEventMapper.toDTO(agendamento);

            String payload = objectMapper.writeValueAsString(eventDTO);

            this.kafkaTemplate.send(topic, String.valueOf(eventDTO.id()), payload);

        } catch (Exception e) {
            log.error("Erro ao publicar evento de agendamento criado: {}", e.getMessage(), e);
            throw new RuntimeException("Erro ao publicar evento de agendamento criado", e);
        }
    }
}

