package com.senaye.docuask.service;

import com.senaye.docuask.dto.Document;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DocumentService {
    public final List<Document> documents = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);


    public List<Document> findAllDocs() {
        return new ArrayList<>(documents);
    }


    public Document createDocument(Document request) {
        Document newDoc = new Document(nextId.getAndIncrement(), request.title(), request.description(), Instant.now());
        documents.add(newDoc);
        return newDoc;
    }


    public Optional <Document> findById(Long id) {
        return documents.stream()
                .filter(doc -> doc.id().equals(id))
                .findFirst();
    }

}
