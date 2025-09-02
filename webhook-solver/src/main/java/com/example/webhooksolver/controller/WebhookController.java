package com.example.webhooksolver.controller;

import com.example.webhooksolver.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    @Autowired
    private WebhookService webhookService;

    @GetMapping("/test")
    public String testWebhook() {
        webhookService.sendWebhook("{\"message\":\"Test webhook from REST endpoint\"}");
        return "Test webhook sent! Check console for details.";
    }

    @PostMapping("/receive")
    public String receiveWebhook(@RequestBody String payload) {
        System.out.println("📩 Received webhook: " + payload);
        return "Webhook received successfully!";
    }

    @GetMapping("/url")
    public String getWebhookUrl() {
        return "Generated Webhook URL: " + webhookService.getGeneratedWebhookUrl();
    }
    
    @GetMapping("/status")
    public String status() {
        return "✅ Webhook Solver Application is running on port 8081";
    }
}