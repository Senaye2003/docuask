package com.senaye.docuask.service;

import com.senaye.docuask.dto.Document;
import com.senaye.docuask.dto.DocumentRepo;
import com.senaye.docuask.exceptions.DocumentExceptionHandler;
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
        return documentRepo.findById(id).orElseThrow(()-> new DocumentExceptionHandler("Document with id " + id + " not found"));
    }


    public Document createDocument(Document newDocument) {
        Document newDoc = new Document(newDocument.getTitle(), newDocument.getDescription(), Instant.now());
        return documentRepo.save(newDoc);
    }

    public void deleteById(Long id) {
        Document newDoc = findById(id);
        documentRepo.delete(newDoc);
    }

    public Document updateDocument(Document updatedDocument) {
        Document document = new Document(updatedDocument.getTitle(), updatedDocument.getDescription(), Instant.now());
        return documentRepo.save(document);
    }

    public void search(String search) {
        List<Document> documents = documentRepo.findAllByTitleContainingIgnoreCase(search);
    }
}
