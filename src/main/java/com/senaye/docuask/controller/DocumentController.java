package com.senaye.docuask.controller;

import com.senaye.docuask.dto.Document;
import com.senaye.docuask.service.DocumentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/documents")
public class DocumentController {
    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }
    @GetMapping
    public ResponseEntity <List<Document>> getAllDocuments(){
        return ResponseEntity.ok(documentService.findAllDocs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Document> getDocumentById(@PathVariable Long id){
        return ResponseEntity.of(documentService.findById(id));
    }

    @PostMapping
    public ResponseEntity <Document> createDocument(@RequestBody Document request){
        Document created = documentService.createDocument(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

}
