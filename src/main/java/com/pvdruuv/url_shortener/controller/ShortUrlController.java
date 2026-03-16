package com.pvdruuv.url_shortener.controller;

import com.pvdruuv.url_shortener.dto.CreateShortUrlRequest;
import com.pvdruuv.url_shortener.dto.ShortUrlResponse;
import com.pvdruuv.url_shortener.dto.UpdateUrlRequest;
import com.pvdruuv.url_shortener.dto.UrlStatsResponse;
import com.pvdruuv.url_shortener.entity.ShortUrl;
import com.pvdruuv.url_shortener.entity.UrlAccessedEvent;
import com.pvdruuv.url_shortener.service.KafkaProducer;
import com.pvdruuv.url_shortener.service.ShortUrlService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class ShortUrlController {

    private final ShortUrlService service;
    private final KafkaProducer producer;

    public ShortUrlController(ShortUrlService service, KafkaProducer producer) {
        this.service = service;
        this.producer = producer;
    }

    @PostMapping("/urls")
    public ShortUrlResponse create(@RequestBody @Valid CreateShortUrlRequest request){
        return service.create(request);
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code){
        String url = service.getOriginalUrl(code);

        producer.send("url-accessed", new UrlAccessedEvent(code));

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(url))
                .build();
    }

    @GetMapping("/urls/{code}/stats")
    public UrlStatsResponse getStats(@PathVariable String code){
        return service.getStats(code);
    }

    @PutMapping("/{code}")
    public ResponseEntity<Void> updateUrl(@PathVariable String code, @RequestBody UpdateUrlRequest request){
        service.updateUrl(code, request.newUrl());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable String code){
        service.delete(code);

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<ShortUrl> getAll(){
        return service.getAll();
    }
}
