package com.example.parcial2ncapas.service.impl;

import com.example.parcial2ncapas.common.mappers.ExampleMapper;
import com.example.parcial2ncapas.domain.dto.request.ExampleRequest;
import com.example.parcial2ncapas.repository.ExampleRepository;
import com.example.parcial2ncapas.service.ExampleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ExampleServiceImpl implements ExampleService {

    private final ExampleRepository exampleRepository;
    private final ExampleMapper exampleMapper;

    @Override
    public void createExampleEntity(ExampleRequest request) {
        exampleRepository.save(exampleMapper.toEntity(request));
    }

    @Override
    public void deleteExampleEntityById(UUID id) {
        exampleRepository.deleteById(id);
    }
}
