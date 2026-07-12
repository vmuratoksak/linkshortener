package com.ornek.linkshortener.service;

import com.ornek.linkshortener.entity.Link;
import com.ornek.linkshortener.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class LinkService {

    @Autowired
    private LinkRepository linkRepository;

    // Uzun linki al, kısa kod üret, veritabanına kaydet
    public Link createShortLink(String originalUrl) {
        String shortCode = generateShortCode();

        while (linkRepository.findByShortCode(shortCode).isPresent()) {
            shortCode = generateShortCode();
        }

        Link link = new Link();
        link.setOriginalUrl(originalUrl);
        link.setShortCode(shortCode);
        link.setCreatedAt(LocalDateTime.now());

        // 🔥 24 saat sonrasını expire olarak ayarla
        link.setExpireAt(LocalDateTime.now().plusHours(24));

        link.setClickCount(0);
        return linkRepository.save(link);
    }

    // Kısa koda göre orijinal linki getir
    public Optional<Link> getOriginalUrl(String shortCode) {
        return linkRepository.findByShortCode(shortCode);
    }

    // Tıklanma sayısını artır
    public void incrementClickCount(Link link) {
        link.setClickCount(link.getClickCount() + 1);
        linkRepository.save(link);
    }

    // Tüm linkleri listele (opsiyonel)
    public List<Link> getAllLinks() {
        return linkRepository.findAll();
    }

    // Rastgele 6 karakterli kısa kod üret
    private String generateShortCode() {
        String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            sb.append(characters.charAt(random.nextInt(characters.length())));
        }

        return sb.toString();
    }
}
