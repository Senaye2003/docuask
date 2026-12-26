package com.senaye.docuask.dto;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DocumentRepo extends JpaRepository<Document, Long> {
}

