package com.ericajavaproagent.alertaabrigo.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataAlertaRepository extends JpaRepository<AlertaJpaEntity, UUID> {
}
