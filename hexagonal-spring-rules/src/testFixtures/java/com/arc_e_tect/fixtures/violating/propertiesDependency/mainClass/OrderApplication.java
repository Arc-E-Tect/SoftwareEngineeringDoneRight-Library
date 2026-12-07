package com.arc_e_tect.fixtures.violating.propertiesDependency.mainClass;

import com.arc_e_tect.fixtures.violating.propertiesDependency.mainClass.configuration.OrderProperties;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Violates the properties-dependency rule: the main class resides outside the configuration packages
 * and references a properties class. Move the annotation to a configuration class, or use
 * {@code @ConfigurationPropertiesScan}.
 */
@SpringBootApplication
@EnableConfigurationProperties(OrderProperties.class)
public class OrderApplication {
}
