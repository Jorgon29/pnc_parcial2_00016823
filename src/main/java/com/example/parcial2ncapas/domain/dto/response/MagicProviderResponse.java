package com.example.parcial2ncapas.domain.dto.response;

import com.example.parcial2ncapas.common.enums.ArticleType;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Builder
@Data
public class MagicProviderResponse {
    private UUID id;
    private String name;
    private ArticleType type;
}
