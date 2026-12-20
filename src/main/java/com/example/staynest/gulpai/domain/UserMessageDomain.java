package com.example.staynest.gulpai.domain;

import java.time.Instant;

public record UserMessageDomain(
        String clientMessageId,
        String conversationId,
        String senderId,
        String receiverId,
        String type,
        String message,
        Instant sentAt
) {
}
