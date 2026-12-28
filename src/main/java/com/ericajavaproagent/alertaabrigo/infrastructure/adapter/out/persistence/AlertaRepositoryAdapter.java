package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.out.persistence;

import com.ericajavaproagent.alertaabrigo.domain.model.Alerta;
import com.ericajavaproagent.alertaabrigo.domain.port.AlertaRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AlertaRepositoryAdapter implements AlertaRepositoryPort {

    private final SpringDataAlertaRepository springDataRepository;
    private final AlertaMapper mapper;

    public AlertaRepositoryAdapter(SpringDataAlertaRepository springDataRepository, AlertaMapper mapper) {
        this.springDataRepository = springDataRepository;
        this.mapper = mapper;
    }

    @Override
    public void salvar(Alerta alerta) {
        springDataRepository.save(mapper.toJpa(alerta));
    }

    @Override
    public Optional<Alerta> buscarPorId(UUID id) {
        return springDataRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Alerta> listarTodos() {
        return springDataRepository.findAll().stream().map(mapper::toDomain).toList();
    }
}
