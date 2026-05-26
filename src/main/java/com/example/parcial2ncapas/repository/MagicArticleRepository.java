package com.example.parcial2ncapas.repository;

import com.example.parcial2ncapas.domain.entity.MagicArticleEntity;
import com.example.parcial2ncapas.domain.entity.MagicProviderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MagicArticleRepository extends JpaRepository<MagicArticleEntity, UUID> {

    Optional<MagicArticleEntity> findByNameIgnoreCase(String name);
    List<MagicArticleEntity> findByProviderId(UUID id);
}
