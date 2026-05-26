package com.example.parcial2ncapas.domain.dto.request;

import com.example.parcial2ncapas.common.enums.ArticleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class MagicProviderRequest {
    @NotBlank
    private String name;
    @NotNull
    private ArticleType type;
}
