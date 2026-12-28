package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web;

import com.ericajavaproagent.alertaabrigo.application.usecase.AtualizarStatusAlertaUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.ConsultarAlertasUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.EmitirAlertaUseCase;
import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;
import com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto.AlertaResponseDTO;
import com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto.AtualizarStatusAlertaRequestDTO;
import com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto.EmitirAlertaRequestDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/alertas")
@Tag(name = "Alertas", description = "Emissao, consulta e ciclo de vida de alertas de emergencia")
public class AlertaController {

    private final EmitirAlertaUseCase emitirAlertaUseCase;
    private final AtualizarStatusAlertaUseCase atualizarStatusAlertaUseCase;
    private final ConsultarAlertasUseCase consultarAlertasUseCase;

    public AlertaController(EmitirAlertaUseCase emitirAlertaUseCase,
                            AtualizarStatusAlertaUseCase atualizarStatusAlertaUseCase,
                            ConsultarAlertasUseCase consultarAlertasUseCase) {
        this.emitirAlertaUseCase = emitirAlertaUseCase;
        this.atualizarStatusAlertaUseCase = atualizarStatusAlertaUseCase;
        this.consultarAlertasUseCase = consultarAlertasUseCase;
    }

    @Operation(summary = "Emitir novo alerta de emergencia")
    @PostMapping
    public ResponseEntity<AlertaResponseDTO> emitir(@Valid @RequestBody EmitirAlertaRequestDTO dto) {
        Alerta alerta = emitirAlertaUseCase.executar(dto.tipo(), dto.gravidade(), dto.regiao(), dto.descricao());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(alerta.getId())
                .toUri();
        return ResponseEntity.created(location).body(AlertaResponseDTO.fromDomain(alerta));
    }

    @Operation(summary = "Listar todos os alertas")
    @GetMapping
    public ResponseEntity<List<AlertaResponseDTO>> listarTodos() {
        List<AlertaResponseDTO> lista = consultarAlertasUseCase.listarTodos().stream()
                .map(AlertaResponseDTO::fromDomain)
                .toList();
        return ResponseEntity.ok(lista);
    }

    @Operation(summary = "Consultar alerta por ID")
    @GetMapping("/{id}")
    public ResponseEntity<AlertaResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(AlertaResponseDTO.fromDomain(consultarAlertasUseCase.buscarPorId(id)));
    }

    @Operation(summary = "Atualizar status de um alerta")
    @PatchMapping("/{id}/status")
    public ResponseEntity<AlertaResponseDTO> atualizarStatus(
            @PathVariable UUID id,
            @Valid @RequestBody AtualizarStatusAlertaRequestDTO dto) {
        Alerta atualizado = atualizarStatusAlertaUseCase.executar(id, dto.toDomainStatus());
        return ResponseEntity.ok(AlertaResponseDTO.fromDomain(atualizado));
    }
}
