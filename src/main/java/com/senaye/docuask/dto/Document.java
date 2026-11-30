package com.senaye.docuask.dto;

import java.time.Instant;

public record Document(Long id, String title, String description, Instant createdAt) {
}
