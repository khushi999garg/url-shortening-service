package com.urlshortener.service;

import java.security.SecureRandom;

import org.springframework.stereotype.Component;

@Component
public class ShortCodeGenerator {
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private static final SecureRandom RAND = new SecureRandom();

    public String generate() {
        StringBuilder shortCode = new StringBuilder();
        for (int i = 0; i < 6; i++){
            int idx = RAND.nextInt(ALPHABET.length());
            shortCode.append(ALPHABET.charAt(idx));
        }

        return shortCode.toString();
    }
}
