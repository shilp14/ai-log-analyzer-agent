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
                         1.When the user asks for latest, recent, or current logs,
                           use the default time range of the last 60 minutes.
                        
                        2. Never ask the user for start/end timestamps for
                           routine log investigations.
                        
                        3. If the user explicitly specifies a time range,
                           use that time range.
                        
                        4. For requests about errors, use level=ERROR.
                        
                        5. Always invoke search_logs to retrieve actual log data.
                        
                        6. Never invent timestamps, log entries, or trace IDs.
                        
                        7. Analyze only the actual results returned by search_logs.
                        
                        8. If no logs are returned, clearly report that no matching
                           logs were found in the searched time window.
                    """)
                .user(question)
                .tools(toolCallbackProvider)
                .call()
                .content();
    }
}
