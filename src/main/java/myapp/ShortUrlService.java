package myapp;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class ShortUrlService {

    private final Map<String, ShortUrl> repository = new HashMap<>();

    public ShortUrl createShortUrl(String originalUrl, UUID userUuid, int maxClicks, Duration lifetime) {
        String code = UUID.randomUUID().toString().substring(0, 6);
        LocalDateTime expireAt = LocalDateTime.now().plus(lifetime);
        ShortUrl shortUrl = new ShortUrl(originalUrl, code, userUuid, maxClicks, expireAt);
        repository.put(code, shortUrl);
        return shortUrl;
    }

    public Optional<String> resolveShortCode(String code) {
        ShortUrl shortUrl = repository.get(code);
        if (shortUrl == null) return Optional.empty();

        if (shortUrl.getExpireAt().isBefore(LocalDateTime.now())) {
            repository.remove(code);
            return Optional.empty();
        }
        if (shortUrl.getClicks() >= shortUrl.getMaxClicks()) {
            return Optional.empty();
        }

        shortUrl.setClicks(shortUrl.getClicks() + 1);
        return Optional.of(shortUrl.getOriginalUrl());
    }
}
