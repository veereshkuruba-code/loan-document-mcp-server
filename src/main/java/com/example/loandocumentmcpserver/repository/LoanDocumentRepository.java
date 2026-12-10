package com.example.loandocumentmcpserver.repository;

import com.example.loandocumentmcpserver.entity.LoanDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanDocumentRepository
        extends JpaRepository<LoanDocument, String> {

    List<LoanDocument> findAllByApplicationIdOrderByCreatedAtDesc(
            String applicationId
    );

    List<LoanDocument> findAllByApplicationIdAndDocumentTypeIgnoreCaseOrderByCreatedAtDesc(
            String applicationId,
            String documentType
    );
}