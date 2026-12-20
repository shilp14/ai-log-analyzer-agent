package com.ai.log.analyzer.ailoganalyzeragent;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AiLogAnalyzerAgentApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiLogAnalyzerAgentApplication.class, args);
    }
    @PostConstruct
    public void checkKeycloakConfiguration() {
        System.out.println("KEYCLOAK_CLIENT_ID: "
                + System.getenv("KEYCLOAK_CLIENT_ID"));

        System.out.println("KEYCLOAK_CLIENT_SECRET configured: "
                + (System.getenv("KEYCLOAK_CLIENT_SECRET") != null
                && !System.getenv("KEYCLOAK_CLIENT_SECRET").isBlank()));
    }
}
