package com.pvdruuv.url_shortener.consumer;

import com.pvdruuv.url_shortener.entity.UrlAccessedEvent;
import com.pvdruuv.url_shortener.repository.ShortUrlRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UrlAccessConsumer {

    private final ShortUrlRepository repository;

    public UrlAccessConsumer(ShortUrlRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "url-accessed")
    public void consume(UrlAccessedEvent event){

        repository.findByShortCode(event.shortCode())
                .ifPresent(url -> {
                    url.increaseAccessCount();
                    repository.save(url);
                });
    }
}
