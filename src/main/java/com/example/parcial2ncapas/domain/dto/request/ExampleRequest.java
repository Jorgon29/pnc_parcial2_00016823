package com.example.parcial2ncapas.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ExampleRequest {

    @NotBlank
    private String text;
}
