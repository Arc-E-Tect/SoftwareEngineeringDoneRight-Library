package com.arc_e_tect.fixtures.violating.naming.configurationNamedProperties.configuration;

import org.springframework.context.annotation.Configuration;

/**
 * Violates the configuration naming rule: it wires the application but is named like a properties class.
 */
@Configuration
public class MailProperties {
}
