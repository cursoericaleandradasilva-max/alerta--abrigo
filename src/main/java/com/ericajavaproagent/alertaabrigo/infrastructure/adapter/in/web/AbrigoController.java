package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web;

import com.ericajavaproagent.alertaabrigo.application.usecase.AlocarVagasAbrigoUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.CadastrarAbrigoUseCase;
import com.ericajavaproagent.alertaabrigo.application.usecase.ConsultarAbrigosUseCase;
import com.ericajavaproagent.alertaabrigo.domain.model.Abrigo;
import com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto.AbrigoResponseDTO;
import com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto.CadastrarAbrigoRequestDTO;
import com.ericajavaproagent.alertaabrigo.infrastructure.adapter.in.web.dto.MovimentarVagasRequestDTO;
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
@RequestMapping("/api/v1/abrigos")
@Tag(name = "Abrigos", description = "Cadastro, consulta de disponibilidade e alocacao de vagas em abrigos")
public class AbrigoController {

    private final CadastrarAbrigoUseCase cadastrarAbrigoUseCase;
    private final AlocarVagasAbrigoUseCase alocarVagasAbrigoUseCase;
    private final ConsultarAbrigosUseCase consultarAbrigosUseCase;

    public AbrigoController(CadastrarAbrigoUseCase cadastrarAbrigoUseCase,
                            AlocarVagasAbrigoUseCase alocarVagasAbrigoUseCase,
                            ConsultarAbrigosUseCase consultarAbrigosUseCase) {
        this.cadastrarAbrigoUseCase = cadastrarAbrigoUseCase;
        this.alocarVagasAbrigoUseCase = alocarVagasAbrigoUseCase;
        this.consultarAbrigosUseCase = consultarAbrigosUseCase;
    }

    @Operation(summary = "Cadastrar novo abrigo de emergencia")
    @PostMapping
    public ResponseEntity<AbrigoResponseDTO> cadastrar(@Valid @RequestBody CadastrarAbrigoRequestDTO dto) {
        Abrigo abrigo = cadastrarAbrigoUseCase.executar(dto.nome(), dto.endereco(), dto.regiao(), dto.capacidadeTotal());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(abrigo.getId())
                .toUri();
        return ResponseEntity.created(location).body(AbrigoResponseDTO.fromDomain(abrigo));
    }

    @Operation(summary = "Listar abrigos cadastrados")
    @GetMapping
    public ResponseEntity<List<AbrigoResponseDTO>> listarTodos() {
        List<AbrigoResponseDTO> lista = consultarAbrigosUseCase.listarTodos().stream()
                .map(AbrigoResponseDTO::fromDomain)
                .toList();
        return ResponseEntity.ok(lista);
    }

    @Operation(summary = "Buscar abrigos disponiveis por regiao")
    @GetMapping("/disponiveis")
    public ResponseEntity<List<AbrigoResponseDTO>> listarDisponiveis(
            @RequestParam(value = "regiao", required = false, defaultValue = "") String regiao,
            @RequestParam(value = "vagasMinimas", required = false, defaultValue = "1") int vagasMinimas) {
        List<AbrigoResponseDTO> lista = consultarAbrigosUseCase.listarDisponiveisPorRegiao(regiao, vagasMinimas).stream()
                .map(AbrigoResponseDTO::fromDomain)
                .toList();
        return ResponseEntity.ok(lista);
    }

    @Operation(summary = "Consultar abrigo por ID")
    @GetMapping("/{id}")
    public ResponseEntity<AbrigoResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(AbrigoResponseDTO.fromDomain(consultarAbrigosUseCase.buscarPorId(id)));
    }

    @Operation(summary = "Ocupar vagas em um abrigo")
    @PatchMapping("/{id}/ocupacoes")
    public ResponseEntity<AbrigoResponseDTO> ocuparVagas(
            @PathVariable UUID id,
            @Valid @RequestBody MovimentarVagasRequestDTO dto) {
        Abrigo atualizado = alocarVagasAbrigoUseCase.ocuparVagas(id, dto.quantidade());
        return ResponseEntity.ok(AbrigoResponseDTO.fromDomain(atualizado));
    }

    @Operation(summary = "Liberar vagas em um abrigo")
    @PatchMapping("/{id}/liberacoes")
    public ResponseEntity<AbrigoResponseDTO> liberarVagas(
            @PathVariable UUID id,
            @Valid @RequestBody MovimentarVagasRequestDTO dto) {
        Abrigo atualizado = alocarVagasAbrigoUseCase.liberarVagas(id, dto.quantidade());
        return ResponseEntity.ok(AbrigoResponseDTO.fromDomain(atualizado));
    }
}
