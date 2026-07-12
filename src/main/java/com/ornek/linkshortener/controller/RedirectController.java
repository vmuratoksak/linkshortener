package com.ornek.linkshortener.controller;

import com.ornek.linkshortener.entity.Link;
import com.ornek.linkshortener.service.LinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;

@Controller
public class RedirectController {

    @Autowired
    private LinkService linkService;

    @GetMapping("/r/{shortCode}")
    public void redirectToOriginal(@PathVariable String shortCode, HttpServletResponse response) throws IOException {
        Optional<Link> optionalLink = linkService.getOriginalUrl(shortCode);

        if (optionalLink.isPresent()) {
            Link link = optionalLink.get();

            // 🔥 Expire süresi kontrolü
            if (link.getExpireAt() != null && LocalDateTime.now().isAfter(link.getExpireAt())) {
                response.sendError(HttpStatus.GONE.value(), "Bu linkin süresi dolmuştur.");
                return;
            }

            linkService.incrementClickCount(link);
            response.sendRedirect(link.getOriginalUrl());
        } else {
            response.sendError(HttpStatus.NOT_FOUND.value(), "Link bulunamadı.");
        }
    }

        
    }
