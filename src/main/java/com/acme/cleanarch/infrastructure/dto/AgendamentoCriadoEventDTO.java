package com.acme.cleanarch.infrastructure.dto;

public record AgendamentoCriadoEventDTO(
        Long id,
        String titulo,
        String descricao,
        String dataInicio,
        String dataFim,
        String status,
        String usuario,
        String criadoEm,
        String atualizadoEm
) {
}

