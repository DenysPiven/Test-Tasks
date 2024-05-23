package com.railsware.mailtrap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Service
public class MailtrapClient {
    private final String apiUrl;
    private final String apiToken;
    private final RestTemplate restTemplate;

    public MailtrapClient(@Value("${mailtrap.api.url}") String apiUrl,
                          @Value("${mailtrap.api.token}") String apiToken,
                          RestTemplate restTemplate) {
        this.apiUrl = apiUrl;
        this.apiToken = apiToken;
        this.restTemplate = restTemplate;
    }

    public void send(String fromEmail, String fromName, String toEmail, String subject, String text, String html, File attachment) throws IOException {
        Map<String, Object> payload = new HashMap<>();
        Map<String, String> from = new HashMap<>();
        from.put("email", fromEmail);
        from.put("name", fromName);
        payload.put("from", from);

        Map<String, String> to = new HashMap<>();
        to.put("email", toEmail);
        payload.put("to", new Map[]{to});

        payload.put("subject", subject);
        payload.put("text", text != null ? text : "");
        payload.put("html", html != null ? html : "");
        payload.put("category", "Integration Test");

        if (attachment != null) {
            Map<String, String> attachmentMap = new HashMap<>();
            String encodedFile = Base64.getEncoder().encodeToString(Files.readAllBytes(attachment.toPath()));
            attachmentMap.put("filename", attachment.getName());
            attachmentMap.put("content", encodedFile);
            attachmentMap.put("type", Files.probeContentType(attachment.toPath()));
            payload.put("attachments", new Map[]{attachmentMap});
        }

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Api-Token " + apiToken);
        headers.set("Content-Type", "application/json");

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(payload, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, request, String.class);

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Failed to send email: " + response.getBody());
        } else {
            System.out.println("Email sent successfully: " + response.getBody());
        }
    }
}
