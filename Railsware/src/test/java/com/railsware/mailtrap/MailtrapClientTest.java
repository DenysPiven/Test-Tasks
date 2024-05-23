package com.railsware.mailtrap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
public class MailtrapClientTest {

    @Value("${mailtrap.api.url}")
    private String apiUrl;

    @Value("${mailtrap.api.token}")
    private String apiToken;

    private MailtrapClient mailtrapClient;

    @BeforeEach
    void setUp() {
        RestTemplate restTemplate = new RestTemplate();
        mailtrapClient = new MailtrapClient(apiUrl, apiToken, restTemplate);
    }

    @Test
    void testSendEmailWithAllParams() {
        assertDoesNotThrow(() -> mailtrapClient.send(
                "mailtrap@demomailtrap.com",
                "Mailtrap Test",
                "pivden2000@gmail.com",
                "You are awesome!",
                "Congrats for sending test email with Mailtrap!",
                "<h1>Congrats for sending test email with Mailtrap!</h1><p>If you are viewing this email in your inbox – the integration works. Now send your email using our SMTP server and integration of your choice!</p><p>Good luck! Hope it works.</p>",
                new File("path/to/your/attachment.txt")
        ));
    }

    @Test
    void testSendEmailWithMinimalParams() {
        assertDoesNotThrow(() -> mailtrapClient.send(
                "mailtrap@demomailtrap.com",
                "Mailtrap Test",
                "pivden2000@gmail.com",
                "You are awesome!",
                null,
                null,
                null
        ));
    }

    @Test
    void testSendEmailUnauthorized() {
        RestTemplate restTemplate = new RestTemplate();
        MailtrapClient invalidClient = new MailtrapClient(apiUrl, "invalid_token", restTemplate);

        assertThrows(RuntimeException.class, () -> invalidClient.send(
                "mailtrap@demomailtrap.com",
                "Mailtrap Test",
                "pivden2000@gmail.com",
                "You are awesome!",
                "Congrats for sending test email with Mailtrap!",
                "<h1>Congrats for sending test email with Mailtrap!</h1><p>If you are viewing this email in your inbox – the integration works. Now send your email using our SMTP server and integration of your choice!</p><p>Good luck! Hope it works.</p>",
                null
        ));
    }
}
