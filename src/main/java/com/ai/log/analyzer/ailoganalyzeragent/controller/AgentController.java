package com.ai.log.analyzer.ailoganalyzeragent.controller;

import com.ai.log.analyzer.ailoganalyzeragent.service.LogInvestigationAgent;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/agent")

public class AgentController {
    private final LogInvestigationAgent agent;

    public AgentController(LogInvestigationAgent agent){
        this.agent = agent;
    }

    @PostMapping("/investigate")
    public String investigate(@RequestBody AgentRequest request) {
        return agent.investigate(request.question());
    }

    public record AgentRequest(String question) {}

}

