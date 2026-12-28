package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.out.persistence;

import com.ericajavaproagent.alertaabrigo.domain.model.Abrigo;
import org.springframework.stereotype.Component;

@Component
public class AbrigoMapper {

    public AbrigoJpaEntity toJpa(Abrigo domain) {
        return new AbrigoJpaEntity(
                domain.getId(),
                domain.getNome(),
                domain.getEndereco(),
                domain.getRegiao(),
                domain.getCapacidadeTotal(),
                domain.getVagasOcupadas(),
                domain.isAberto()
        );
    }

    public Abrigo toDomain(AbrigoJpaEntity entity) {
        return new Abrigo(
                entity.getId(),
                entity.getNome(),
                entity.getEndereco(),
                entity.getRegiao(),
                entity.getCapacidadeTotal(),
                entity.getVagasOcupadas(),
                entity.isAberto()
        );
    }
}
