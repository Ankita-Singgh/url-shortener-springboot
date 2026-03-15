package com.example.urlshortener.controller;

import com.example.urlshortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
@CrossOrigin(origins = "*")   // ADD THIS LINE
public class UrlController {

    @Autowired
    private UrlService service;

    @PostMapping("/shorten")
    public String shortenUrl(@RequestBody String originalUrl) {
        return service.createShortUrl(originalUrl);
    }

    @GetMapping("/{shortUrl}")
    public void redirect(@PathVariable String shortUrl,
                         HttpServletResponse response) throws IOException {

        String originalUrl = service.getOriginalUrl(shortUrl);

        if(originalUrl != null){
            response.sendRedirect(originalUrl);
        }
    }
}