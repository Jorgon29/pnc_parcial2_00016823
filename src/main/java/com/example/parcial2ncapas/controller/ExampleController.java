package com.example.parcial2ncapas.controller;

import com.example.parcial2ncapas.domain.dto.request.ExampleRequest;
import com.example.parcial2ncapas.service.ExampleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/example")
@RequiredArgsConstructor
public class ExampleController {
    private final ExampleService exampleService;

    @PostMapping
    public ResponseEntity<Void> createExampleEntity(@RequestBody @Valid ExampleRequest exampleRequest) {
        exampleService.createExampleEntity(exampleRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExampleEntityById(@PathVariable UUID id) {
        exampleService.deleteExampleEntityById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
