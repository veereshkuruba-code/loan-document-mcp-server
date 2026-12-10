package com.example.loandocumentmcpserver.repository;

import com.example.loandocumentmcpserver.entity.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanApplicationRepository
        extends JpaRepository<LoanApplication, String> {
}