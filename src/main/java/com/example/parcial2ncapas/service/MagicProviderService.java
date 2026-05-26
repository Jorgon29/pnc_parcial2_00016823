package com.example.parcial2ncapas.service;

import com.example.parcial2ncapas.domain.dto.request.MagicProviderRequest;
import com.example.parcial2ncapas.domain.dto.response.MagicProviderResponse;

import java.util.UUID;

public interface MagicProviderService {
    public void createMagicProvider(MagicProviderRequest magicProviderRequest);
    public void updateMagicProvider(MagicProviderRequest magicProviderRequest, UUID id);
    public void deleteMagicProvider(UUID id);
    public MagicProviderResponse getMagicProvider(UUID id);
}
