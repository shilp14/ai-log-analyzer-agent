package com.ai.log.analyzer.ailoganalyzeragent.config;

import com.ai.log.analyzer.ailoganalyzeragent.service.LogInvestigationAgent;
import io.modelcontextprotocol.client.McpSyncClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MCPClientDiagnostic implements ApplicationRunner {
    private final List<McpSyncClient> mcpSyncClients;

    private final SyncMcpToolCallbackProvider
            toolCallbackProvider;

    private static final Logger log = LoggerFactory.getLogger(MCPClientDiagnostic.class);




    public MCPClientDiagnostic(List<McpSyncClient> mcpSyncClients, SyncMcpToolCallbackProvider toolCallbackProvider){

         this.mcpSyncClients = mcpSyncClients;
         this.toolCallbackProvider = toolCallbackProvider;
     }

    @Override
    public void run(ApplicationArguments args) throws Exception {

        log.info("MCP clients count: {}",
                mcpSyncClients.size());

        for (McpSyncClient client : mcpSyncClients) {
            var result = client.listTools();

            log.info("MCP server tools: {}",
                    result.tools().stream()
                            .map(tool -> tool.name())
                            .toList());
        }

        var callbacks =
                toolCallbackProvider.getToolCallbacks();

        log.info("Spring AI callback count: {}",
                callbacks.length);

        for (var callback : callbacks) {
            log.info("Registered callback: {}",
                    callback.getToolDefinition().name());
        }


    }
}
