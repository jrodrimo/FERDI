package com.example.tshirtagent.application.orchestration;

import java.util.UUID;

public interface AgentService {
    AgentReply handleMessage(UUID configurationId, String userMessage);
}
