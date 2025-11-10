package myapp;

import java.time.LocalDateTime;
import java.util.UUID;

public class ShortUrl {
    private final String originalUrl;
    private final String shortCode;
    private final UUID userUuid;
    private final int maxClicks;
    private int clicks;
    private final LocalDateTime expireAt;

    public ShortUrl(String originalUrl, String shortCode, UUID userUuid, int maxClicks, LocalDateTime expireAt) {
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.userUuid = userUuid;
        this.maxClicks = maxClicks;
        this.expireAt = expireAt;
        this.clicks = 0;
    }

    public String getOriginalUrl() { return originalUrl; }
    public String getShortCode() { return shortCode; }
    public UUID getUserUuid() { return userUuid; }
    public int getMaxClicks() { return maxClicks; }
    public int getClicks() { return clicks; }
    public LocalDateTime getExpireAt() { return expireAt; }

    public void setClicks(int clicks) {
        this.clicks = clicks;
    }
}
