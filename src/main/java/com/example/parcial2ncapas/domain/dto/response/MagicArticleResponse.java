package com.example.parcial2ncapas.domain.dto.response;

import com.example.parcial2ncapas.common.enums.ArticleType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Builder
@Data
public class MagicArticleResponse {
    private UUID id;
    private String name;
    private BigDecimal price;
    private ArticleType type;
    private MagicProviderResponse provider;
}
