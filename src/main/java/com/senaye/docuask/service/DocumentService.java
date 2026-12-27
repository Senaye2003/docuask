package com.senaye.docuask.service;

import com.senaye.docuask.dto.Document;
import com.senaye.docuask.dto.DocumentRepo;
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


    public Document create(Document newDocument) {
        Document newDoc = new Document(newDocument.getTitle(), newDocument.getDescription(), Instant.now());
        return documentRepo.save(newDoc);
    }

    public void delete(Long id) {
        Document newDoc = findById(id);
        documentRepo.delete(newDoc);
    }

    public Document update(Long id, Document updatedDocument) {
        Document doc = findById(updatedDocument.getId());
        doc.setTitle(updatedDocument.getTitle());
        doc.setDescription(updatedDocument.getDescription());
        return documentRepo.save(doc);
    }

    public List<Document> search(String title) {
        return documentRepo.findAllByTitleContainingIgnoreCase(title);
    }
}
