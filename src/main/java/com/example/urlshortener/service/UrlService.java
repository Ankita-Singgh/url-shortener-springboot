package com.example.urlshortener.service;

import com.example.urlshortener.entity.Url;
import com.example.urlshortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repository;

    public String createShortUrl(String originalUrl) {

        String shortUrl = UUID.randomUUID().toString().substring(0,6);

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortUrl(shortUrl);

        repository.save(url);

        return shortUrl;
    }

    public String getOriginalUrl(String shortUrl){

        Url url = repository.findByShortUrl(shortUrl);

        if(url != null){
            return url.getOriginalUrl();
        }

        return null;
    }

}