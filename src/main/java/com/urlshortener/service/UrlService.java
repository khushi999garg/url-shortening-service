package com.urlshortener.service;

import org.springframework.stereotype.Service;

import com.urlshortener.entity.Url;
import com.urlshortener.repository.UrlRepository;

@Service
public class UrlService {
    private final ShortCodeGenerator shortCodeGenerator;
    private final UrlRepository urlRepository;

    public UrlService(ShortCodeGenerator shortCodeGenerator, UrlRepository urlRepository) {
        this.shortCodeGenerator = shortCodeGenerator;
        this.urlRepository = urlRepository;
    }

    private String generateUniqueShortCode() {
        String shortCode;
        do {
            shortCode = this.shortCodeGenerator.generate();
        } while (this.urlRepository.existsByShortCode(shortCode));

        return shortCode;
    }

    public Url createUrl(String url) {
        Url newUrl = new Url();

        newUrl.setUrl(url);
        newUrl.setShortCode(generateUniqueShortCode());

        return urlRepository.save(newUrl);
    }
}
