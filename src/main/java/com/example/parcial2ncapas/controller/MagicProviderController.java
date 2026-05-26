package com.example.parcial2ncapas.controller;

import com.example.parcial2ncapas.domain.dto.request.MagicArticleRequest;
import com.example.parcial2ncapas.domain.dto.request.MagicProviderRequest;
import com.example.parcial2ncapas.domain.dto.response.MagicProviderResponse;
import com.example.parcial2ncapas.service.MagicArticleService;
import com.example.parcial2ncapas.service.MagicProviderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/providers")
@RequiredArgsConstructor
public class MagicProviderController {
    private final MagicProviderService magicProviderService;

    @PostMapping
    public ResponseEntity<Void> createMagicArticle(@RequestBody @Valid MagicProviderRequest magicProviderRequest){
        magicProviderService.createMagicProvider(magicProviderRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/id")
    public ResponseEntity<MagicProviderResponse> getMagicProviderById(@RequestParam UUID id){
        return ResponseEntity.ok(
                magicProviderService.getMagicProvider(id)
        );
    }

    @PutMapping("/id")
    public ResponseEntity<Void>  updateMagicProviderById(@RequestBody MagicProviderRequest magicProviderRequest, @RequestParam UUID id){
        magicProviderService.updateMagicProvider(magicProviderRequest,id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/id")
    public ResponseEntity<Void>  deleteMagicProviderById(@RequestParam UUID id){
        magicProviderService.deleteMagicProvider(id);
        return ResponseEntity.noContent().build();
    }

}
