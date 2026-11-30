package com.senaye.docuask.dto;

import java.time.Instant;

public record CreateDocumentRecord(long id, String title, String description, Instant createdAt) {
}
