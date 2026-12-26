package com.senaye.docuask.controller;

import com.senaye.docuask.dto.Document;
import com.senaye.docuask.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/documents")
public class DocumentController {
    private DocumentService documentService;
    public DocumentController(DocumentService documentService) {
        this.documentSerivice = documentService;
    }

    @GetMapping
    public List<Document> findAll() {
        return documentService.findAll();
    }

    @GetMapping("/{id}")
    public Document findById(@PathVariable Long id) {
        return documentService.findById(id);
    }

    @PostMapping
    public Document save(@RequestBody Document document) {

        return documentService.createDocument(document);
    }





}
