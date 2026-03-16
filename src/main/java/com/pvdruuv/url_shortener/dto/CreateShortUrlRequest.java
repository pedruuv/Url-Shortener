package com.pvdruuv.url_shortener.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateShortUrlRequest(
        @NotBlank(message = "URL cannot be empty")
        String url,
        Integer expiresInDays
) {
}
