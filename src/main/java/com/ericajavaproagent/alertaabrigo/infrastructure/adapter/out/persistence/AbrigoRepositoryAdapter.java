package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.out.persistence;

import com.ericajavaproagent.alertaabrigo.domain.model.Abrigo;
import com.ericajavaproagent.alertaabrigo.domain.port.AbrigoRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AbrigoRepositoryAdapter implements AbrigoRepositoryPort {

    private final SpringDataAbrigoRepository springDataRepository;
    private final AbrigoMapper mapper;

    public AbrigoRepositoryAdapter(SpringDataAbrigoRepository springDataRepository, AbrigoMapper mapper) {
        this.springDataRepository = springDataRepository;
        this.mapper = mapper;
    }

    @Override
    public void salvar(Abrigo abrigo) {
        springDataRepository.save(mapper.toJpa(abrigo));
    }

    @Override
    public Optional<Abrigo> buscarPorId(UUID id) {
        return springDataRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Abrigo> listarTodos() {
        return springDataRepository.findAll().stream().map(mapper::toDomain).toList();
    }
}
