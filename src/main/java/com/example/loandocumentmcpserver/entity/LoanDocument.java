package com.example.loandocumentmcpserver.entity;

import com.example.loandocumentmcpserver.enums.DocumentIngestionStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "loan_document", schema = "mcp_demo")
@RequiredArgsConstructor
public class LoanDocument {

    @Id
    @Column(name = "document_id", length = 50)
    private String documentId;

    @Column(name = "application_id", nullable = false, length = 50)
    private String applicationId;

    @Column(name = "document_type", nullable = false, length = 50)
    private String documentType;

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @Enumerated(EnumType.STRING)
    @Column(name = "ingestion_status", nullable = false, length = 30)
    private DocumentIngestionStatus ingestionStatus;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}