package com.example.webhooksolver;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {

    @Value("${webhook.url}")
    private String webhookUrl;

    @Value("${webhook.accessToken}")
    private String accessToken;

    @Value("${app.generateWebhookUrl}")
    private String generateWebhookUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Sends a payload to the configured webhook URL
     */
    public void sendWebhook(String payload) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Add Authorization header if token is provided
            if (accessToken != null && !accessToken.isEmpty()) {
                headers.set("Authorization", "Bearer " + accessToken);
            }

            HttpEntity<String> request = new HttpEntity<>(payload, headers);

            String response = restTemplate.postForObject(webhookUrl, request, String.class);

            System.out.println("✅ Webhook sent successfully!");
            System.out.println("👉 Response: " + response);

        } catch (Exception e) {
            System.err.println("❌ Failed to send webhook: " + e.getMessage());
        }
    }

    /**
     * Returns the generated webhook URL (from properties)
     */
    public String getGeneratedWebhookUrl() {
        return generateWebhookUrl;
    }
}