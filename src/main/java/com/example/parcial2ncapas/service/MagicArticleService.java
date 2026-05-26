package com.example.parcial2ncapas.service;

import com.example.parcial2ncapas.domain.dto.request.MagicArticleRequest;
import com.example.parcial2ncapas.domain.dto.response.MagicArticleResponse;
import com.example.parcial2ncapas.domain.entity.MagicArticleEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MagicArticleService {
    public void createMagicArticle(MagicArticleRequest magicArticle);
    public void updateMagicArticle(MagicArticleRequest magicArticle, UUID id);
    public void deleteMagicArticle(UUID id);
    public MagicArticleResponse getMagicArticle(UUID id);

}
