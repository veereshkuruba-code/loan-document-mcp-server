package com.example.loandocumentmcpserver.service;

import com.example.loandocumentmcpserver.entity.LoanDocument;
import com.example.loandocumentmcpserver.repository.LoanApplicationRepository;
import com.example.loandocumentmcpserver.repository.LoanDocumentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LoanDocumentService {

    private final LoanDocumentRepository loanDocumentRepository;
    private final LoanApplicationRepository loanApplicationRepository;

    public List<LoanDocument> getDocuments(String applicationId) {

        validateApplication(applicationId);

        return loanDocumentRepository
                .findAllByApplicationIdOrderByCreatedAtDesc(applicationId);
    }

    public List<LoanDocument> searchDocuments(
            String applicationId,
            String documentType
    ) {

        validateApplication(applicationId);

        return loanDocumentRepository
                .findAllByApplicationIdAndDocumentTypeIgnoreCaseOrderByCreatedAtDesc(
                        applicationId,
                        documentType
                );
    }

    private void validateApplication(String applicationId) {

        if (!loanApplicationRepository.existsById(applicationId)) {
            throw new EntityNotFoundException(
                    "Loan application not found: " + applicationId
            );
        }
    }
}