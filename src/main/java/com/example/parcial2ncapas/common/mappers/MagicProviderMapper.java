package com.example.parcial2ncapas.common.mappers;

import com.example.parcial2ncapas.domain.dto.request.MagicProviderRequest;
import com.example.parcial2ncapas.domain.dto.response.MagicArticleResponse;
import com.example.parcial2ncapas.domain.dto.response.MagicProviderResponse;
import com.example.parcial2ncapas.domain.entity.MagicProviderEntity;
import org.springframework.stereotype.Component;

@Component
public class MagicProviderMapper {
    public MagicProviderEntity toEntity(MagicProviderRequest magicProviderRequest) {
        return MagicProviderEntity.builder()
                .type(magicProviderRequest.getType())
                .name(magicProviderRequest.getName())
                .build();
    }

    public MagicProviderResponse toResponse(MagicProviderEntity magicProviderEntity) {
        return MagicProviderResponse.builder()
                .id(magicProviderEntity.getId())
                .name(magicProviderEntity.getName())
                .type(magicProviderEntity.getType())
                .build();
    }
}
