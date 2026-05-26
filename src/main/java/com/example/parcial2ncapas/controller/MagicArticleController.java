package com.example.parcial2ncapas.controller;

import com.example.parcial2ncapas.domain.dto.request.MagicArticleRequest;
import com.example.parcial2ncapas.domain.dto.response.MagicArticleResponse;
import com.example.parcial2ncapas.domain.entity.MagicArticleEntity;
import com.example.parcial2ncapas.service.MagicArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/artefacts")
@RequiredArgsConstructor
public class MagicArticleController {
    private final MagicArticleService magicArticleService;

    @GetMapping("/id")
    public ResponseEntity<MagicArticleResponse> getMagicArticleById(@RequestParam UUID id) {
        return ResponseEntity.ok(magicArticleService.getMagicArticle(id));
    }

    @PutMapping("/id")
    public ResponseEntity<Void> updateMagicArticle(@RequestBody @Valid MagicArticleRequest magicArticleRequest, @RequestParam UUID id) {
        magicArticleService.updateMagicArticle(magicArticleRequest, id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @DeleteMapping("/id")
    public ResponseEntity<Void> deleteMagicArticleById(@RequestParam UUID id) {
        magicArticleService.deleteMagicArticle(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping
    public ResponseEntity<Void>  createMagicArticle(@RequestBody @Valid MagicArticleRequest magicArticleRequest) {
        magicArticleService.createMagicArticle(magicArticleRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
