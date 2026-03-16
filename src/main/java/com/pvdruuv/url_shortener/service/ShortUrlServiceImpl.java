package com.pvdruuv.url_shortener.service;

import com.pvdruuv.url_shortener.dto.CreateShortUrlRequest;
import com.pvdruuv.url_shortener.dto.ShortUrlResponse;
import com.pvdruuv.url_shortener.dto.UrlStatsResponse;
import com.pvdruuv.url_shortener.entity.ShortUrl;
import com.pvdruuv.url_shortener.repository.ShortUrlRepository;
import com.pvdruuv.url_shortener.util.Base62Encoder;
import com.pvdruuv.url_shortener.util.ShortCodeGenerator;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShortUrlServiceImpl implements ShortUrlService{
    private final ShortUrlRepository repository;

    public ShortUrlServiceImpl(ShortUrlRepository repository) {
        this.repository = repository;
    }

    @Transactional
    @Override
    public ShortUrlResponse create(CreateShortUrlRequest request) {

        LocalDateTime expiresAt = null;

        if(request.expiresInDays() != null){
            expiresAt = LocalDateTime.now().plusDays(request.expiresInDays());
        }

        ShortUrl shortUrl = new ShortUrl(request.url(), expiresAt);
        repository.save(shortUrl);

        String code = ShortCodeGenerator.generate(shortUrl.getId());
        shortUrl.setShortCode(code);

        return new ShortUrlResponse("http://localhost:8080/" + code);
    }

    @Override
    @Cacheable(value = "urls", key = "#code")
    public String getOriginalUrl(String code) {

        ShortUrl shortUrl = repository.findByShortCode(code)
                .orElseThrow();

        if(shortUrl.isExpired()){
            throw new ResponseStatusException(HttpStatus.GONE, "Link expired");
        }

        shortUrl.increaseAccessCount();

        return shortUrl.getOriginaUrl();
    }

    @Override
    public UrlStatsResponse getStats(String code) {
        ShortUrl shortUrl = repository.findByShortCode(code)
                .orElseThrow();

        return new UrlStatsResponse(
                shortUrl.getOriginaUrl(),
                shortUrl.getShortCode(),
                shortUrl.getAccessCount(),
                shortUrl.getCreatedAt()
        );
    }

    @Override
    @CacheEvict(value = "urls", key = "#code")
    public void updateUrl(String code, String newUrl) {
        ShortUrl url = repository.findByShortCode(code)
                .orElseThrow();

        url.setOriginaUrl(newUrl);

        repository.save(url);
    }

    @Override
    @CacheEvict(value = "urls", key = "#code")
    public void delete(String code) {
        ShortUrl url = repository.findByShortCode(code)
                .orElseThrow();

        repository.delete(url);
    }

    @Override
    public List<ShortUrl> getAll() {
        return repository.findAll().stream().toList();
    }
}
