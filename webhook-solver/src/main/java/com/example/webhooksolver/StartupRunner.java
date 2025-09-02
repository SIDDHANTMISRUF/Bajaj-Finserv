package com.example.webhooksolver;

import com.example.webhooksolver.service.WebhookService; // Add this import
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class StartupRunner implements CommandLineRunner {

    private final WebhookService webhookService;

    public StartupRunner(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @Override
    public void run(String... args) {
        System.out.println("🚀 Application started!");

        // Send a test webhook
        webhookService.sendWebhook("{\"message\":\"Hello from StartupRunner!\"}");

        // Print the generated webhook URL
        System.out.println("Generated Webhook URL: " + webhookService.getGeneratedWebhookUrl());
    }
}
