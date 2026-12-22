package com.example.staynest.gulpai.modals;

public record AiRateLimitData(
        int rateLimitPerMinute,
        int rateLimitPerDay
) {
}
