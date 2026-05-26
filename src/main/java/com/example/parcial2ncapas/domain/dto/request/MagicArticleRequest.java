package com.example.parcial2ncapas.domain.dto.request;

import com.example.parcial2ncapas.common.enums.ArticleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@AllArgsConstructor
@Builder
public class MagicArticleRequest {

    @NotBlank
    private String name;

    @NotNull
    private ArticleType type;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotNull
    private UUID magicProvider;
}
