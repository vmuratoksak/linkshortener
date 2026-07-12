package com.ornek.linkshortener.controller;

import com.ornek.linkshortener.entity.Link;
import com.ornek.linkshortener.service.LinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class LinkController {

    @Autowired
    private LinkService linkService;

    // 1) Uzun linki kısalt
    @PostMapping("/shorten")
    public ResponseEntity<String> shortenUrl(@RequestBody String originalUrl) {
        Link link = linkService.createShortLink(originalUrl);
        String shortUrl = "http://localhost:8080/r/" + link.getShortCode();
        return ResponseEntity.ok(shortUrl);
    }

    // 2) Tüm kayıtlı linkleri listele (opsiyonel)
    @GetMapping("/all")
    public List<Link> getAllLinks() {
        return linkService.getAllLinks();
    }
}
