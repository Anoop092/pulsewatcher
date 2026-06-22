package com.github.anoop92.pulsewatch.error;

import java.time.LocalDateTime;

public record ErrorResponse(String message, LocalDateTime timeStamp) {
}
