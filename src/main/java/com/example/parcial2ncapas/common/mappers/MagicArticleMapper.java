package com.example.parcial2ncapas.common.mappers;

import com.example.parcial2ncapas.domain.dto.request.MagicArticleRequest;
import com.example.parcial2ncapas.domain.dto.response.MagicArticleResponse;
import com.example.parcial2ncapas.domain.entity.MagicArticleEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MagicArticleMapper {
    private final MagicProviderMapper magicProviderMapper;
    public MagicArticleEntity toEntity(MagicArticleRequest magicArticle) {
        return MagicArticleEntity.builder()
                .price(magicArticle.getPrice())
                .name(magicArticle.getName())
                .type(magicArticle.getType())
                .build();
    }

    public MagicArticleResponse toResponse(MagicArticleEntity magicArticle) {
        return MagicArticleResponse.builder()
                .provider(magicProviderMapper.toResponse(magicArticle.getProvider()))
                .type(magicArticle.getType())
                .price(magicArticle.getPrice())
                .name(magicArticle.getName())

                .build();
    }

}
