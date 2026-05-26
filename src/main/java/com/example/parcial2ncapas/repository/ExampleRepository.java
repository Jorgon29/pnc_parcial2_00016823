package com.example.parcial2ncapas.repository;

import com.example.parcial2ncapas.domain.entity.ExampleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ExampleRepository extends JpaRepository<ExampleEntity, UUID> {

}
