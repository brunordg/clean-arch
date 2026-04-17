package com.acme.cleanarch.infrastructure.presentation;

import com.acme.cleanarch.core.entities.Agendamento;
import com.acme.cleanarch.core.usecases.*;
import com.acme.cleanarch.infrastructure.dto.AgendamentoCreateRequest;
import com.acme.cleanarch.infrastructure.dto.AgendamentoResponse;
import com.acme.cleanarch.infrastructure.dto.AgendamentoUpdateRequest;
import com.acme.cleanarch.infrastructure.mapper.AgendamentoCreateMapper;
import com.acme.cleanarch.infrastructure.mapper.AgendamentoResponseMapper;
import com.acme.cleanarch.infrastructure.mapper.AgendamentoUpdateRequestMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/agendamento")
public class AgendamentoController {

    private final CriarAgendamentoUC criarAgendamentoUC;

    private final BuscarAgendamentoPorIdUC buscarAgendamentoPorIdUC;

    private final AtualizarAgendamentoUC atualizarAgendamentoUC;

    private final CancelarAgendamentoUC cancelarAgendamentoUC;

    private final ConcluirAgendamentoUC concluirAgendamentoUC;

    private final AgendamentoCreateMapper agendamentoCreateMapper;

    private final AgendamentoResponseMapper agendamentoResponseMapper;

    private final AgendamentoUpdateRequestMapper agendamentoUpdateRequestMapper;

    public AgendamentoController(CriarAgendamentoUC criarAgendamentoUC,
                                 BuscarAgendamentoPorIdUC buscarAgendamentoPorIdUC,
                                 AtualizarAgendamentoUC atualizarAgendamentoUC,
                                 CancelarAgendamentoUC cancelarAgendamentoUC,
                                 ConcluirAgendamentoUC concluirAgendamentoUC,
                                 AgendamentoCreateMapper agendamentoCreateMapper,
                                 AgendamentoResponseMapper agendamentoResponseMapper,
                                 AgendamentoUpdateRequestMapper agendamentoUpdateRequestMapper) {
        this.criarAgendamentoUC = criarAgendamentoUC;
        this.buscarAgendamentoPorIdUC = buscarAgendamentoPorIdUC;
        this.atualizarAgendamentoUC = atualizarAgendamentoUC;
        this.cancelarAgendamentoUC = cancelarAgendamentoUC;
        this.concluirAgendamentoUC = concluirAgendamentoUC;
        this.agendamentoCreateMapper = agendamentoCreateMapper;
        this.agendamentoResponseMapper = agendamentoResponseMapper;
        this.agendamentoUpdateRequestMapper = agendamentoUpdateRequestMapper;
    }

    @PostMapping
    public ResponseEntity<AgendamentoResponse> criarAgendamento(@RequestBody @Valid AgendamentoCreateRequest request) {
        var result = criarAgendamentoUC.execute(agendamentoCreateMapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(agendamentoResponseMapper.toDTO(result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(agendamentoResponseMapper.toDTO(buscarAgendamentoPorIdUC.execute(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AgendamentoResponse> atualizarAgendamento(@PathVariable Long id,
                                                                    @RequestBody @Valid AgendamentoUpdateRequest request) {
        Agendamento existente = buscarAgendamentoPorIdUC.execute(id);


        Agendamento atualizado = atualizarAgendamentoUC.execute(agendamentoUpdateRequestMapper.toDomain(existente, request));
        return ResponseEntity.ok(agendamentoResponseMapper.toDTO(atualizado));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<AgendamentoResponse> cancelarAgendamento(@PathVariable Long id) {
        return ResponseEntity.ok(agendamentoResponseMapper.toDTO(cancelarAgendamentoUC.execute(id)));
    }

    @PatchMapping("/{id}/concluir")
    public ResponseEntity<AgendamentoResponse> concluirAgendamento(@PathVariable Long id) {
        return ResponseEntity.ok(agendamentoResponseMapper.toDTO(concluirAgendamentoUC.execute(id)));
    }
}
