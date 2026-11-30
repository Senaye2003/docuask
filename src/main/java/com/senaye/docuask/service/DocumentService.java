package com.senaye.docuask.service;
import com.senaye.docuask.dto.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface DocumentService {
    Document createDocument(Long id, String title, String description, Instant createdAt);

    public Optional<Document> findById(Long id);

    List<Document> findAllDocs();

}


