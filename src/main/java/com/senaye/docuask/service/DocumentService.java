package com.senaye.docuask.service;

import com.senaye.docuask.dto.CreateDocumentRequest;
import com.senaye.docuask.dto.UpdateDocumentRequest;
import com.senaye.docuask.model.Document;
import com.senaye.docuask.repository.DocumentRepo;
import com.senaye.docuask.exceptions.DocumentNotFoundExceptionHandler;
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
        return documentRepo.findById(id).orElseThrow(()-> new DocumentNotFoundExceptionHandler("Document with id " + id + " not found"));
    }


    public Document create(CreateDocumentRequest newDocument) {
        Document newDoc = new Document(newDocument.title(), newDocument.description(), Instant.now());
        return documentRepo.save(newDoc);
    }

    public void delete(Long id) {
        Document newDoc = findById(id);
        documentRepo.delete(newDoc);
    }

    public Document update(Long id, UpdateDocumentRequest updatedDocument) {
        Document doc = findById(id);
        doc.setTitle(updatedDocument.title());
        doc.setDescription(updatedDocument.description());
        return documentRepo.save(doc);
    }

    public List<Document> search(String title) {
        return documentRepo.findAllByTitleContainingIgnoreCase(title);
    }
}
