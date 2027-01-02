package com.senaye.docuask.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateDocumentRequest(
        @NotBlank(message = "Title can not be empty.")
        @Size(max = 100, message = "The number characters should be fewer than 100.")
        String title,

        @NotBlank(message = "description can not be empty.")
        @Size(max = 200, message = "The number characters should be fewer than 200.")
        String description
) {}
