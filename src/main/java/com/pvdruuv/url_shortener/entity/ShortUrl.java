package com.pvdruuv.url_shortener.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class ShortUrl {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String originaUrl;
    private String shortCode;
    private Long accessCount;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;

    protected ShortUrl() {
    }

    public ShortUrl(String originaUrl, LocalDateTime expiresAt) {
        this.originaUrl = originaUrl;
        this.accessCount = 0L;
        this.createdAt = LocalDateTime.now();
        this.expiresAt = expiresAt;
    }

    public boolean isExpired(){
        return expiresAt != null && LocalDateTime.now().isAfter(expiresAt);
    }

    public void increaseAccessCount(){
        accessCount++;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOriginaUrl() {
        return originaUrl;
    }

    public void setOriginaUrl(String originaUrl) {
        this.originaUrl = originaUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public Long getAccessCount() {
        return accessCount;
    }

    public void setAccessCount(Long accessCount) {
        this.accessCount = accessCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }
}
