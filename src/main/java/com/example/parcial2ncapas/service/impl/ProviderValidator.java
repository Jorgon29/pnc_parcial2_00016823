package com.example.parcial2ncapas.service.impl;

import com.example.parcial2ncapas.domain.entity.MagicArticleEntity;
import com.example.parcial2ncapas.repository.MagicArticleRepository;
import com.example.parcial2ncapas.repository.MagicProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProviderValidator {
    private final MagicProviderRepository magicProviderRepository;
    private final MagicArticleRepository magicArticleRepository;

    public Boolean articleExists(UUID id) {
        List<MagicArticleEntity> articles = magicArticleRepository.findByProviderId(id);
        return !articles.isEmpty();
    }
}
