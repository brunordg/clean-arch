package com.acme.cleanarch.infrastructure.persistence.repository;

import com.acme.cleanarch.infrastructure.persistence.entity.AgendamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface AgendamentoRepository extends JpaRepository<AgendamentoEntity, Long> {

    @Query("""
            SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END
            FROM AgendamentoEntity a
            WHERE a.usuario = :usuario
                AND a.status = com.acme.cleanarch.core.enums.StatusAgendamento.AGENDADO
                AND (a.dataInicio < :fim AND a.dataFim > :inicio)
                AND (:ignoreId IS NULL OR a.id <> :ignoreId)
            """)
    boolean existsConflito(@Param("usuario") String usuario,
                           @Param("inicio")LocalDateTime inicio,
                           @Param("fim") LocalDateTime fim,
                           @Param("ignoreId") Long ignoreId);

}
