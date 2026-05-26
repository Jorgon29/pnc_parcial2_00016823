package com.example.parcial2ncapas.domain.entity;

import com.example.parcial2ncapas.common.enums.ArticleType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "magic_provider")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class MagicProviderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column
    @Enumerated(EnumType.STRING)
    private ArticleType type;
}
