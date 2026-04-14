package com.example.tshirtagent.application.orchestration;

import com.example.tshirtagent.application.service.ValidationService;
import com.example.tshirtagent.domain.model.ValidationResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DefaultAgentService implements AgentService {

    private final ValidationService validationService;

    public DefaultAgentService(ValidationService validationService) {
        this.validationService = validationService;
    }

    @Override
    public AgentReply handleMessage(UUID configurationId, String userMessage) {
        ValidationResult result = validationService.validate(configurationId);
        if (!result.valid()) {
            return new AgentReply(
                    "Your design is not valid yet. Review the rule issues before moving to preview or export.",
                    result.issues().stream().map(issue -> issue.message()).toList()
            );
        }

        return new AgentReply(
                "Your current configuration is valid. You can export it or connect a rendering service next.",
                List.of("Export production spec", "Render preview", "Upload artwork")
        );
    }
}
