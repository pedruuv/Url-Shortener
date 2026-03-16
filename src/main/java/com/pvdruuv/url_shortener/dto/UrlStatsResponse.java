package com.pvdruuv.url_shortener.dto;

import java.time.LocalDateTime;

public record UrlStatsResponse(
        String originalUrl,
        String shortCode,
        Long accessCount,
        LocalDateTime createdAt
) {
}
