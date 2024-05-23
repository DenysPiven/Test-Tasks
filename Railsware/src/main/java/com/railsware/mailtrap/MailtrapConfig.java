package com.railsware.mailtrap;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class MailtrapConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
