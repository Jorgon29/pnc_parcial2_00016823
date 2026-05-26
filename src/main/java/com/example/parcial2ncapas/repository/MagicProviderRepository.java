package com.example.parcial2ncapas.repository;

import com.example.parcial2ncapas.domain.entity.MagicProviderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MagicProviderRepository extends JpaRepository<MagicProviderEntity, UUID> {
}
