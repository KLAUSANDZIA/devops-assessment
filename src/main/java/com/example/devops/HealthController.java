package com.example.devops;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/")
    public String home() {
        return """
                <html>
                <head><title>DevOps Assessment</title></head>
                <body>
                    <h1>DevOps CI/CD Pipeline Application</h1>
                    <p>Spring Boot application is running successfully!</p>
                    <p>Java 17 | Docker | Kubernetes | GitHub Actions | ArgoCD</p>
                    <a href="/api/health">Check Application Health</a>
                </body>
                </html>
                """;
    }

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "UP",
                "application", "devops-assessment",
                "message", "Application is healthy"
        );
    }
}
