package com.petshop.care.repository;

import com.petshop.care.model.ServicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IServicoRepository extends JpaRepository<ServicoEntity, Long> {
}
