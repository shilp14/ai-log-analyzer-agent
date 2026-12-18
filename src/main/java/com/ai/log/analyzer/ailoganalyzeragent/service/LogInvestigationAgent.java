package com.ai.log.analyzer.ailoganalyzeragent.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class LogInvestigationAgent {

    private final ChatClient chatClient;

    private static final Logger log = LoggerFactory.getLogger(LogInvestigationAgent.class);



    private final ToolCallbackProvider toolCallbackProvider;


    public LogInvestigationAgent(ChatClient chatClient, ToolCallbackProvider syncMcpToolCallbackProvider){
        this.chatClient = chatClient;
        this.toolCallbackProvider = syncMcpToolCallbackProvider;
    }

    public String investigate(String question) {
        log.info("Available MCP tools:");

        for (var tool : toolCallbackProvider.getToolCallbacks()) {
            log.info("Tool: {}", tool.getToolDefinition().name());
            log.info("Description: {}", tool.getToolDefinition().description());
        }

        return chatClient.prompt()
                .system("""
                    You are an AI production log investigation agent.

                    You have access to MCP tools for searching
                    application logs.

                    Instructions:

                    1. Understand the user's investigation request.
                    2. Use search_logs when actual log data is needed.
                    3. Never invent log entries or trace IDs.
                    4. Analyze the returned log entries.
                    5. Identify recurring errors and patterns.
                    6. Clearly distinguish observed facts from hypotheses.
                    7. If evidence is insufficient, explain what is missing.
                    """)
                .user(question)
                .tools(toolCallbackProvider)
                .call()
                .content();
    }
}
