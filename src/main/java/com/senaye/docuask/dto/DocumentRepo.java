package com.senaye.docuask.dto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface DocumentRepo extends JpaRepository<Document, Long> {

    List<Document> findAllByTitleContainingIgnoreCase(String search);
}

