package com.example.url_shortener.service;

import com.example.url_shortener.entity.UrlMapping;
import com.example.url_shortener.exception.UrlNotFoundException;
import com.example.url_shortener.repo.UrlMappingRepository;
import org.springframework.stereotype.Service;

@Service
public class UrlMappingService {

    private final UrlMappingRepository repository;
    private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public UrlMappingService(UrlMappingRepository repository) {
        this.repository = repository;
    }

    public String createShortUrl(String longUrl) {
        //Save to DB first to generate the Auto-Increment ID
        UrlMapping mapping = new UrlMapping();
        mapping.setLongUrl(longUrl);
        repository.save(mapping);

        //Convert the unique ID to Base62
        String code = toBase62(mapping.getId());

        //Update the entry with the code
        mapping.setShortCode(code);
        repository.save(mapping);

        return code;
    }

    public String getOriginalUrl(String shortCode) {
        // 1. Find the entity in the DB
        UrlMapping mapping = repository.findByShortCode(shortCode);

        if (mapping == null) {
            throw new UrlNotFoundException("Short code not found: " + shortCode);
        }

        return mapping.getLongUrl();
    }

    private String toBase62(long n) {
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            long rem = n % 62;
            n = n / 62;
            sb.append(BASE62.charAt((int) rem));
        }
        return sb.reverse().toString();
    }
}