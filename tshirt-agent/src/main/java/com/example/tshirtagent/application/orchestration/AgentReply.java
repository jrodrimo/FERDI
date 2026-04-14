package com.example.tshirtagent.application.orchestration;

import java.util.List;

public record AgentReply(String message, List<String> suggestedActions) {
}
