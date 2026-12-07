package com.arc_e_tect.example.spring.namingconventions.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Violation: holds settings bound from outside, but is named like a wiring class.
 */
@ConfigurationProperties("mail")
public record MailConfiguration(String host, int port) {
}
