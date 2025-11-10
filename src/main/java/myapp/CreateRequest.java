package myapp;

public class CreateRequest {
    private String originalUrl;
    private int maxClicks;
    private int lifetimeDays;

    public String getOriginalUrl() { return originalUrl; }
    public void setOriginalUrl(String originalUrl) { this.originalUrl = originalUrl; }
    public int getMaxClicks() { return maxClicks; }
    public void setMaxClicks(int maxClicks) { this.maxClicks = maxClicks; }
    public int getLifetimeDays() { return lifetimeDays; }
    public void setLifetimeDays(int lifetimeDays) { this.lifetimeDays = lifetimeDays; }
}
