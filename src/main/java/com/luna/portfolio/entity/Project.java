package com.luna.portfolio.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)

public class Project {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=120)
    private String title;          // 프로젝트 이름

    @Column(nullable=false, length=300)
    private String summary;        // 한두 줄 요약

    @Column(length=150)
    private String techStack;      // "Java, Spring Boot, H2"

    @Lob @Column(nullable=false)
    private String description;    // 상세 설명

    private String projectUrl;     // 선택
    private String repoUrl;        // 선택

    @CreatedDate @Column(updatable=false)
    private LocalDateTime createdAt;

    // getter/setter
}

