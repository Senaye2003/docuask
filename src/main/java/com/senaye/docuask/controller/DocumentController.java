package com.senaye.docuask.controller;

import com.senaye.docuask.dto.CreateDocumentRequest;
import com.senaye.docuask.dto.UpdateDocumentRequest;
import com.senaye.docuask.model.Document;
import com.senaye.docuask.exceptions.DocumentNotFoundExceptionHandler;
import com.senaye.docuask.service.DocumentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/documents")
public class DocumentController {
    private DocumentService documentService;
    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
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
    public ResponseEntity<Document> create(@Valid @RequestBody CreateDocumentRequest document) {
        return ResponseEntity.status(HttpStatus.CREATED).body(documentService.create(document));
    }

    @PutMapping("/{id}")
    public Document update(@PathVariable Long id, @Valid @RequestBody UpdateDocumentRequest document) {
        return documentService.update(id, document);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        documentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<Document> search(@RequestParam String title) {
        return documentService.search(title);
    }

    @ExceptionHandler(DocumentNotFoundExceptionHandler.class)
    public ResponseEntity<String> handleDocumentNotFoundException(DocumentNotFoundExceptionHandler handler) {
        return new ResponseEntity<>(handler.getMessage(), HttpStatus.NOT_FOUND);
    }

}
