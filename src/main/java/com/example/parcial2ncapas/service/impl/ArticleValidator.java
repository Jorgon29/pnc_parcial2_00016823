package com.example.parcial2ncapas.service.impl;

import com.example.parcial2ncapas.common.enums.ArticleType;
import com.example.parcial2ncapas.domain.dto.request.MagicArticleRequest;
import com.example.parcial2ncapas.domain.entity.MagicArticleEntity;
import com.example.parcial2ncapas.domain.entity.MagicProviderEntity;
import com.example.parcial2ncapas.repository.MagicArticleRepository;
import com.example.parcial2ncapas.repository.MagicProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ArticleValidator {
    private final MagicArticleRepository magicArticleRepository;
    private final MagicProviderRepository magicProviderRepository;

    public Boolean nameAlreadyInUse(String name){
        Optional<MagicArticleEntity> magicArticleRequest = magicArticleRepository.findByNameIgnoreCase(name);
        return magicArticleRequest.isPresent();
    }

    public Boolean nameAlreadyInUseOnUpdate(String name, UUID id) {
        Optional<MagicArticleEntity> magicArticleRequest = magicArticleRepository.findByNameIgnoreCase(name);

        return magicArticleRequest.isPresent() && !magicArticleRequest.get().getId().equals(id);
    }

    public Optional<MagicProviderEntity> findProvider(UUID id){
        return magicProviderRepository.findById(id);
    }

    public Boolean typesProviderArticleMatch(ArticleType provider, ArticleType article){
        return provider.equals(article);
    }
}
