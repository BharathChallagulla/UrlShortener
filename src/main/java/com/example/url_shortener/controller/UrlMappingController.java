package com.example.url_shortener.controller;

import com.example.url_shortener.dto.UrlRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.example.url_shortener.service.UrlMappingService;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/v1") // Defines the base URL for all endpoints
public class UrlMappingController {

    // We need to inject our service here
    private final UrlMappingService service;

    public UrlMappingController(UrlMappingService service) {
        this.service = service;
    }

    @PostMapping("/shorten")
    public String shortenUrl(@RequestBody @Valid UrlRequest request){
        String longUrl = request.getLongUrl();
        return service.createShortUrl(longUrl);
    }

    @GetMapping("/{shortCode}")
    public void redirect(@PathVariable("shortCode") String shortCode, HttpServletResponse response) throws IOException {
        if (!shortCode.matches("^[a-zA-Z0-9]+$")) {
            throw new IllegalArgumentException("Invalid short code format. Only letters and numbers are allowed.");
        }

        String originalUrl = service.getOriginalUrl(shortCode);
        response.sendRedirect(originalUrl);
    }

}