package com.example.loandocumentmcpserver.entity;

import com.example.loandocumentmcpserver.enums.LoanApplicationStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "loan_application", schema = "mcp_demo")
@RequiredArgsConstructor
public class LoanApplication {

    @Id
    @Column(name = "application_id", length = 50)
    private String applicationId;

    @Column(name = "customer_id", nullable = false, length = 50)
    private String customerId;

    @Column(name = "applicant_name", nullable = false, length = 150)
    private String applicantName;

    @Column(name = "business_name", length = 200)
    private String businessName;

    @Column(name = "loan_product", nullable = false, length = 100)
    private String loanProduct;

    @Column(name = "requested_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedAmount;

    @Column(name = "tenure_months", nullable = false)
    private Integer tenureMonths;

    @Enumerated(EnumType.STRING)
    @Column(name = "application_status", nullable = false, length = 30)
    private LoanApplicationStatus applicationStatus;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}