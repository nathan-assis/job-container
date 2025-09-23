package com.nathanassis.jobcontainer.models;

import com.nathanassis.jobcontainer.models.enums.LevelEnum;
import com.nathanassis.jobcontainer.models.enums.SourceEnum;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = Job.TABLE_NAME)
public class Job {
    public final static String TABLE_NAME = "jobs";

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, unique = false, updatable = false, length = 100)
    private String title;

    @Column(name = "description", nullable = false, unique = false, updatable = false)
    private String description;

    @Column(name = "url", nullable = false, unique = false, updatable = false)
    private String url;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "source", nullable = false, unique = false, updatable = false)
    private SourceEnum source;

    @Enumerated(EnumType.ORDINAL)
    @Column(name = "level", nullable = false, unique = false, updatable = false)
    private LevelEnum level;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, unique = false, updatable = false)
    private LocalDateTime createdAt;

    public Job() {
    }

    public Job(String title, String description, SourceEnum source, String url, LevelEnum level) {
        this.title = title;
        this.description = description;
        this.source = source;
        this.url = url;
        this.level = level;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public SourceEnum getSource() {
        return source;
    }

    public String getUrl() {
        return url;
    }

    public LevelEnum getLevel() {
        return level;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
