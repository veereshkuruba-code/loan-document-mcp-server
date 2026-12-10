package com.example.loandocumentmcpserver.dto.repsonse;

import com.example.loandocumentmcpserver.entity.LoanApplication;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record LoanApplicationResponse(
        String applicationId,
        String customerId,
        String applicantName,
        String businessName,
        String loanProduct,
        BigDecimal requestedAmount,
        Integer tenureMonths,
        String applicationStatus,
        LocalDateTime createdAt
) {

    public static LoanApplicationResponse from(LoanApplication application) {

        return new LoanApplicationResponse(
                application.getApplicationId(),
                application.getCustomerId(),
                application.getApplicantName(),
                application.getBusinessName(),
                application.getLoanProduct(),
                application.getRequestedAmount(),
                application.getTenureMonths(),
                application.getApplicationStatus().name(),
                application.getCreatedAt()
        );
    }
}