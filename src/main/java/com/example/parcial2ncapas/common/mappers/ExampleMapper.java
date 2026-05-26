package com.example.parcial2ncapas.common.mappers;

import com.example.parcial2ncapas.domain.dto.request.ExampleRequest;
import com.example.parcial2ncapas.domain.dto.response.ExampleResponse;
import com.example.parcial2ncapas.domain.entity.ExampleEntity;
import org.springframework.stereotype.Component;

@Component
public class ExampleMapper {
    public ExampleEntity toEntity(ExampleRequest exampleRequest) {
        return  ExampleEntity.builder().text(exampleRequest.getText()).build();
    }

    public ExampleResponse toResponse(ExampleEntity exampleEntity) {
        return ExampleResponse.builder().text(exampleEntity.getText()).build();
    }
}
