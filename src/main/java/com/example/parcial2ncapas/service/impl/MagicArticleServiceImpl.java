package com.example.parcial2ncapas.service.impl;

import com.example.parcial2ncapas.common.mappers.MagicArticleMapper;
import com.example.parcial2ncapas.domain.dto.request.MagicArticleRequest;
import com.example.parcial2ncapas.domain.dto.response.MagicArticleResponse;
import com.example.parcial2ncapas.domain.entity.MagicArticleEntity;
import com.example.parcial2ncapas.domain.entity.MagicProviderEntity;
import com.example.parcial2ncapas.exceptions.NameAlreadyInUseException;
import com.example.parcial2ncapas.exceptions.NotFoundException;
import com.example.parcial2ncapas.exceptions.ProviderArticleTypeMismatchException;
import com.example.parcial2ncapas.exceptions.ProviderNotFoundException;
import com.example.parcial2ncapas.repository.MagicArticleRepository;
import com.example.parcial2ncapas.service.MagicArticleService;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MagicArticleServiceImpl implements MagicArticleService {
    private final MagicArticleRepository repository;
    private final MagicArticleMapper mapper;
    private final ArticleValidator validator;

    @Override
    public void createMagicArticle(MagicArticleRequest magicArticle) {
        if (validator.nameAlreadyInUse(magicArticle.getName())) {
            throw new NameAlreadyInUseException("Name already exists");
        }

        Optional<MagicProviderEntity> provider = validator.findProvider(magicArticle.getMagicProvider());

        if (provider.isEmpty()) {
            throw new ProviderNotFoundException("Provider not found");
        }

        if (!validator.typesProviderArticleMatch(
                provider.get().getType(), magicArticle.getType()
        )) {
            throw new ProviderArticleTypeMismatchException("Type mismatch");
        }

        repository.save(mapper.toEntity(magicArticle));
    }

    @Override
    public void updateMagicArticle(MagicArticleRequest magicArticle, UUID id) {
        if (validator.nameAlreadyInUseOnUpdate(magicArticle.getName(), id)) {
            throw new NameAlreadyInUseException("Name already exists");
        }

        Optional<MagicProviderEntity> provider = validator.findProvider(magicArticle.getMagicProvider());

        if (provider.isEmpty()) {
            throw new ProviderNotFoundException("Provider not found");
        }

        if (!validator.typesProviderArticleMatch(
                provider.get().getType(), magicArticle.getType()
        )) {
            throw new ProviderArticleTypeMismatchException("Type mismatch");
        }

        MagicArticleEntity entity = mapper.toEntity(magicArticle);
        entity.setId(id);
        repository.save(entity);
    }

    @Override
    public void deleteMagicArticle(UUID id) {
        repository.deleteById(id);
    }

    @Override
    public MagicArticleResponse getMagicArticle(UUID id) {
        MagicArticleEntity entity = repository.findById(id).orElseThrow(() ->new NotFoundException("MagicArticle not found"));
        return mapper.toResponse(entity);
    }
}
