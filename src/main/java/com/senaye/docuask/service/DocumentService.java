package com.senaye.docuask.service;

import com.senaye.docuask.dto.Document;
import com.senaye.docuask.dto.DocumentRepo;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;


@Service
public class DocumentService {
    public final DocumentRepo documentRepo;
    public DocumentService(DocumentRepo documentRepo) {
        this.documentRepo = documentRepo;
    }

    long nextId = 1;

    public List<Document> findAll() {
        return documentRepo.findAll();
    }

    public Document findById(Long id) {
        return documentRepo.findById(id).orElse(null);
    }


    public Document createDocument(Document newDocument) {
        Document newDoc = new Document(newDocument.getTitle(), newDocument.getDescription(), Instant.now());
        return documentRepo.save(newDoc);
    }
}
