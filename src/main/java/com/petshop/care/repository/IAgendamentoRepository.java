package com.petshop.care.repository;

import com.petshop.care.model.AgendamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAgendamentoRepository extends JpaRepository<AgendamentoEntity, Long> {
}
