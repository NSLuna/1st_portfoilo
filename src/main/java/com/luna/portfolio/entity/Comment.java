package com.luna.portfolio.entity;

import ch.qos.logback.core.joran.spi.HttpUtil;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;

    private String writer;

    private String content;

    private LocalDateTime createdDate = LocalDateTime.now();

}