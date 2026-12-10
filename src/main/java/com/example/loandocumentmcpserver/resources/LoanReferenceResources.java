
package com.example.loandocumentmcpserver.resources;

import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.stereotype.Component;

@Component
public class LoanReferenceResources {

    @McpResource(
            uri = "loan-reference://catalog",
            name = "loan-reference-catalog",
            title = "Loan Reference Catalog",
            description = "Provides reference information about loan application statuses, document ingestion statuses, and example document types.",
            mimeType = "application/json"
    )
    public String getLoanReferenceCatalog() {

        return """
                {
                    "loanApplicationStatuses": [
                        "DRAFT",
                        "UNDER_REVIEW",
                        "APPROVED",
                        "REJECTED",
                        "DISBURSED"
                    ],
                    "documentIngestionStatuses": [
                        "RECEIVED",
                        "PROCESSING",
                        "COMPLETED",
                        "FAILED"
                    ],
                    "exampleDocumentTypes": [
                        "PAN_CARD",
                        "BANK_STATEMENT",
                        "GST_RETURN",
                        "AADHAAR"
                    ]
                }
                """;
    }

}
