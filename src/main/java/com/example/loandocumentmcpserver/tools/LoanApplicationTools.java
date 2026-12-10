package com.example.loandocumentmcpserver.tools;

import com.example.loandocumentmcpserver.dto.repsonse.LoanApplicationResponse;
import com.example.loandocumentmcpserver.service.LoanApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoanApplicationTools {

    private final LoanApplicationService loanApplicationService;

    @McpTool(
            name = "get_loan_application",
            description = "Retrieve loan application details using an application ID.",
            generateOutputSchema = true,
            annotations = @McpTool.McpAnnotations(
                    readOnlyHint = true,
                    destructiveHint = false,
                    openWorldHint = false
            )
    )
    public LoanApplicationResponse getLoanApplication(
            @McpToolParam(
                    description = "Unique loan application ID, for example APP-1001",
                    required = true
            )
            String applicationId
    ) {

        if (applicationId == null || applicationId.isBlank()) {
            throw new IllegalArgumentException("Application ID must not be empty");
        }

        var application = loanApplicationService.getLoanApplication(applicationId);

        return LoanApplicationResponse.from(application);
    }
}