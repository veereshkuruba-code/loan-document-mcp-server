package com.example.loandocumentmcpserver.dto.repsonse;

import com.example.loandocumentmcpserver.entity.LoanDocument;

import java.time.LocalDateTime;

public record LoanDocumentResponse(
        String documentId,
        String applicationId,
        String documentType,
        String fileName,
        String ingestionStatus,
        LocalDateTime createdAt
) {

    public static LoanDocumentResponse from(LoanDocument document) {
        return new LoanDocumentResponse(
                document.getDocumentId(),
                document.getApplicationId(),
                document.getDocumentType(),
                document.getFileName(),
                document.getIngestionStatus().name(),
                document.getCreatedAt()
        );
    }
}