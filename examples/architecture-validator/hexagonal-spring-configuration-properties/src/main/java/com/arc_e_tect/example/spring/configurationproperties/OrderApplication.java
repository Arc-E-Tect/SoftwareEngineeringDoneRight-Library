package com.arc_e_tect.example.spring.configurationproperties;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * Compliant: {@code @ConfigurationPropertiesScan} registers the properties classes without referencing them,
 * so the main class does not depend on the composition root's settings.
 */
@SpringBootApplication
@ConfigurationPropertiesScan
public class OrderApplication {
}
