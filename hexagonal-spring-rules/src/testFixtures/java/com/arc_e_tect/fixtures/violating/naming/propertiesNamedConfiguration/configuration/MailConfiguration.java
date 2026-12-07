package com.arc_e_tect.fixtures.violating.naming.propertiesNamedConfiguration.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Violates the configuration-properties naming rule: it holds bound settings but is named like wiring.
 */
@ConfigurationProperties("mail")
public record MailConfiguration(String host, int port) {
}
