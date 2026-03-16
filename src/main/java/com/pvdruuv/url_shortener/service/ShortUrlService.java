package com.pvdruuv.url_shortener.service;

import com.pvdruuv.url_shortener.dto.CreateShortUrlRequest;
import com.pvdruuv.url_shortener.dto.ShortUrlResponse;
import com.pvdruuv.url_shortener.dto.UrlStatsResponse;
import com.pvdruuv.url_shortener.entity.ShortUrl;

import java.util.List;

public interface ShortUrlService {
    ShortUrlResponse create(CreateShortUrlRequest request);
    String getOriginalUrl(String code);
    UrlStatsResponse getStats(String code);
    void updateUrl(String code, String newUrl);
    void delete(String code);

    List<ShortUrl> getAll();
}
