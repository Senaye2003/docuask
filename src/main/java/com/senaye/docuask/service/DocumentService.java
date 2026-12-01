package com.senaye.docuask.service;
import com.senaye.docuask.dto.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface DocumentService {
    Document createDocument(Document request);

    public Optional<Document> findById(Long id);

    List<Document> findAllDocs();

}


