package com.urlshortener.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "urls")
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false, length = 2048)
    private String url;

    @Column(nullable = false, unique = true, length = 6)
    private  String shortCode;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    @PositiveOrZero
    @Column(nullable = false)
    private Long accessCount = 0L;

    public Long getId(){
        return id;
    }

    public String getUrl(){
        return url;
    }

    public String getShortCode(){
        return shortCode;
    }

    public Long getAccessCount(){
        return accessCount;
    }

    public Instant getCreatedAt(){
        return createdAt;
    }

    public Instant getUpdatedAt(){
        return updatedAt;
    }

    public void setUrl(String url){
        this.url = url;
    }

    public void setShortCode(String shortCode){
        this.shortCode = shortCode;
    }

    public void incrementAccessCount(){
        this.accessCount += 1;
    }

    @PrePersist
    public void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    public void onUpdate(){
        Instant now = Instant.now();
        this.updatedAt = now;
    }
}
