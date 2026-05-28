package com.petshop.care.repository;

import com.petshop.care.model.PetEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPetRepository extends JpaRepository<PetEntity, Long> {
}
