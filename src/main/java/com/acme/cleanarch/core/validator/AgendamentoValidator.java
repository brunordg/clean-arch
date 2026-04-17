package com.acme.cleanarch.core.validator;

import com.acme.cleanarch.core.exceptions.BusinessConflictException;
import com.acme.cleanarch.core.exceptions.BusinessValidationException;
import com.acme.cleanarch.core.gateway.AgendamentoGateway;

import java.time.LocalDateTime;

public final class AgendamentoValidator {

    private AgendamentoValidator() {
    }

    public static void validarIntervalo(LocalDateTime dataInicio, LocalDateTime dataFim) {
        if (dataInicio.isAfter(dataFim)) {
            throw new BusinessValidationException("Data de inicio deve ser anterior a data de fim");
        }
    }

    public static void checarConflito(AgendamentoGateway gateway,
                               String usuario,
                               LocalDateTime dataInicio,
                               LocalDateTime dataFim,
                               Long ignoreId) {
        if (gateway.existsConflito(usuario, dataInicio, dataFim, ignoreId)) {
            throw new BusinessConflictException("Conflito de agendamento para o usuario no intervalo especificado");
        }
    }
}

