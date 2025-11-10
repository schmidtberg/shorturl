package myapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ShortUrlController {

    @Autowired
    private ShortUrlService service;

    @PostMapping("/shorten")
    public ResponseEntity<?> create(@RequestBody CreateRequest req, @RequestHeader("X-User-UUID") UUID userUuid) {
        ShortUrl shortUrl = service.createShortUrl(
            req.getOriginalUrl(), userUuid,
            req.getMaxClicks(), java.time.Duration.ofDays(req.getLifetimeDays()));
        return ResponseEntity.ok(Map.of("shortCode", shortUrl.getShortCode()));
    }

    @GetMapping("/{code}")
    public ResponseEntity<?> redirect(@PathVariable String code) {
        Optional<String> original = service.resolveShortCode(code);
        if (original.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Short URL not found or expired");
        }
        return ResponseEntity.status(HttpStatus.FOUND)
                .header(HttpHeaders.LOCATION, original.get())
                .build();
    }
}
