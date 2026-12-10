
package com.example.loandocumentmcpserver.tools;

import com.example.loandocumentmcpserver.dto.repsonse.LoanDocumentResponse;
import com.example.loandocumentmcpserver.entity.LoanDocument;
import com.example.loandocumentmcpserver.service.LoanDocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LoanDocumentTools {

    private final LoanDocumentService loanDocumentService;

    /**
     * Tool 1:
     * Retrieves all documents associated with a loan application.
     */
    @McpTool(
            name = "list_loan_documents",
            description = "Retrieve all documents associated with a loan application using its application ID.",
            generateOutputSchema = true,
            annotations = @McpTool.McpAnnotations(
                    readOnlyHint = true,
                    destructiveHint = false,
                    openWorldHint = false
            )
    )
    public List<LoanDocumentResponse> listLoanDocuments(
            @McpToolParam(
                    description = "Unique identifier of the loan application, for example APP-1001.",
                    required = true
            )
            String applicationId
    ) {

        validateApplicationId(applicationId);

        List<LoanDocument> documents =
                loanDocumentService.getDocuments(applicationId);

        return documents.stream()
                .map(LoanDocumentResponse::from)
                .toList();
    }

    /**
     * Tool 2:
     * Searches documents using application ID and document type.
     */
    @McpTool(
            name = "search_loan_documents",
            description = "Search documents belonging to a loan application by application ID and document type.",
            generateOutputSchema = true,
            annotations = @McpTool.McpAnnotations(
                    readOnlyHint = true,
                    destructiveHint = false,
                    openWorldHint = false
            )
    )
    public List<LoanDocumentResponse> searchLoanDocuments(
            @McpToolParam(
                    description = "Unique identifier of the loan application, for example APP-1001.",
                    required = true
            )
            String applicationId,

            @McpToolParam(
                    description = "Document type to search for, for example BANK_STATEMENT, PAN_CARD or GST_RETURN.",
                    required = true
            )
            String documentType
    ) {

        validateApplicationId(applicationId);
        validateDocumentType(documentType);

        List<LoanDocument> documents =
                loanDocumentService.searchDocuments(applicationId, documentType);

        return documents.stream()
                .map(LoanDocumentResponse::from)
                .toList();
    }

    private void validateApplicationId(String applicationId) {
        if (applicationId == null || applicationId.isBlank()) {
            throw new IllegalArgumentException("Application ID must not be empty");
        }
    }

    private void validateDocumentType(String documentType) {
        if (documentType == null || documentType.isBlank()) {
            throw new IllegalArgumentException("Document type must not be empty");
        }
    }
}
