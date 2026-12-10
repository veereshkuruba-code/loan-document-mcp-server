package com.example.loandocumentmcpserver.service;

import com.example.loandocumentmcpserver.entity.LoanApplication;
import com.example.loandocumentmcpserver.repository.LoanApplicationRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LoanApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;

    public LoanApplication getLoanApplication(String applicationId) {

        return loanApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Loan application not found: " + applicationId
                ));
    }
}