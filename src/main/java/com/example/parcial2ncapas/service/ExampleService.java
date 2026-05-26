package com.example.parcial2ncapas.service;

import com.example.parcial2ncapas.domain.dto.request.ExampleRequest;

import java.util.UUID;

public interface ExampleService {
    public void createExampleEntity(ExampleRequest request);
    public void deleteExampleEntityById(UUID id);
}
