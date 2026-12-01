package com.example.demo;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class VisitController {

    private final StringRedisTemplate redis;

    @Value("${APP_VERSION:2.0}")
    private String appVersion;

    public VisitController(StringRedisTemplate redis) {
        this.redis = redis;
    }

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of("message", "Java + Redis application is running");
    }

    @GetMapping("/visit")
    public Map<String, String> visit() {
        Long count = redis.opsForValue().increment("visit_count");
        return Map.of("visits", String.valueOf(count));
    }

    @GetMapping("/version")
    public ResponseEntity<Map<String, String>> version() {
        if (appVersion.startsWith("3.")) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Intentional failure in version 3.0"));
        }

        return ResponseEntity.ok(Map.of("version", appVersion));
    }
}
