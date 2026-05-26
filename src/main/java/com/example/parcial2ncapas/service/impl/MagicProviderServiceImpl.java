package com.example.parcial2ncapas.service.impl;

import com.example.parcial2ncapas.common.mappers.MagicProviderMapper;
import com.example.parcial2ncapas.domain.dto.request.MagicProviderRequest;
import com.example.parcial2ncapas.domain.dto.response.MagicProviderResponse;
import com.example.parcial2ncapas.domain.entity.MagicProviderEntity;
import com.example.parcial2ncapas.exceptions.BusyProviderException;
import com.example.parcial2ncapas.exceptions.NotFoundException;
import com.example.parcial2ncapas.repository.MagicProviderRepository;
import com.example.parcial2ncapas.service.MagicProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MagicProviderServiceImpl implements MagicProviderService {
    private final MagicProviderRepository repository;
    private final ProviderValidator validator;
    private final MagicProviderMapper mapper;

    @Override
    public void createMagicProvider(MagicProviderRequest magicProviderRequest) {
        repository.save(mapper.toEntity(magicProviderRequest));
    }

    @Override
    public void updateMagicProvider(MagicProviderRequest magicProviderRequest, UUID id) {
        MagicProviderEntity updated =  mapper.toEntity(magicProviderRequest);
        updated.setId(id);
        repository.save(updated);
    }

    @Override
    public void deleteMagicProvider(UUID id) {
        if(validator.articleExists(id)){
            throw new BusyProviderException("Provider has at least one article");
        }

        repository.deleteById(id);
    }

    @Override
    public MagicProviderResponse getMagicProvider(UUID id) {
        MagicProviderEntity Entity =  repository.findById(id).orElseThrow(()->new NotFoundException("MagicProvider not found"));
        return mapper.toResponse(Entity);
    }
}
