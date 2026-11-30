package com.senaye.docuask.service;

import com.senaye.docuask.dto.Document;

import javax.swing.text.html.Option;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DefaultDocumentService implements DocumentService {
    public final List<Document> documents = new ArrayList<>();

    @Override
    public List<Document> findAllDocs() {
        return new ArrayList<>(documents);
    }

    @Override
    public Document createDocument(Long id, String title, String description, Instant createdAt) {
        Document newDoc = new Document(id, title, description, createdAt);
        documents.add(newDoc);
        return newDoc;
    }


    // use optional to prevent null pointer exception crashes and force the called to handle the case where the id doesnot exist

    @Override
    public Optional <Document> findById(Long id) {
        return documents.stream()
                .filter(doc -> doc.id().equals(id))
                .findFirst();
    }

}
