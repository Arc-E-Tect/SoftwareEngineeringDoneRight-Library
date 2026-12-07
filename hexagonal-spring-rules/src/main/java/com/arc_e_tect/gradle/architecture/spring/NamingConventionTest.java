package com.arc_e_tect.gradle.architecture.spring;

import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;

/**
 * Optional naming convention validation rules for Spring Hexagonal architecture.
 *
 * <p>This rule class enforces naming suffix conventions that are genuinely tied to Spring
 * stereotypes, keeping architectural roles obvious in code review and IDE navigation.
 *
 * <p>Rules validate:
 * <ul>
 *   <li>{@code @Repository}/{@code @RestController}/{@code @Controller} adapters use
 *       role-aligned suffixes</li>
 *   <li>{@code @Configuration} classes use a configuration suffix and
 *       {@code @ConfigurationProperties} classes use a properties suffix, mapping the Spring
 *       annotations to the Architecture Validator plugin's composition-root naming roles</li>
 * </ul>
 *
 * <p>The composition-root rules match direct annotations only, so the {@code @SpringBootApplication}
 * class, which is merely meta-annotated with {@code @Configuration}, is not matched. The suffixes
 * come from {@link RulePackConfiguration#configurationSuffixes()} and
 * {@link RulePackConfiguration#configurationPropertiesSuffixes()}.
 *
 * <p>Framework-agnostic port/domain-service naming conventions (bidirectional suffix
 * checks) live in the Architecture Validator plugin's built-in Hexagonal rule pack, since
 * they apply equally to non-Spring projects and don't reference the Spring API. There is
 * deliberately no built-in or Spring-pack rule enforcing a single outbound-port suffix:
 * real outbound ports are named for their technical role (Repository, Gateway, Publisher,
 * Generator, ...), and no single suffix fits all of them.
 *
 * <p>This class is discovered and included in the rule-pack suite by the Architecture Validator
 * plugin. Each test method defines a separate validation rule.
 *
 * @see RulePackConfiguration
 * @since 0.4.0
 */
class NamingConventionTest {

    private static final String OPT_IN_MESSAGE = "Naming convention rules are opt-in; set architectureValidator.namingConventions.enabled=true to activate";
    private static final String DISABLED_MESSAGE = "Rule disabled via architectureValidator.rules.disabled";

    private final JavaClasses classes = new ClassFileImporter()
            .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
            .importPackages(RulePackConfiguration.basePackage());

    /**
     * Validates that adapter stereotypes use role-aligned suffixes.
     *
     * <p>Repository stereotypes should read as repository/adapter implementations,
     * and web controllers should read as controller entry points.
     */
    @Test
    void adaptersShouldHaveConsistentSuffix() {
        Assumptions.assumeTrue(RulePackConfiguration.namingConventionsEnabled(), OPT_IN_MESSAGE);

        classes()
                .that().resideInAnyPackage(RulePackConfiguration.adapters())
                .and().areAnnotatedWith("org.springframework.stereotype.Repository")
                .should().haveSimpleNameEndingWith("Repository")
                .orShould().haveSimpleNameEndingWith("Adapter")
                .because("Repository adapters should use repository-oriented suffixes to signal their role")
                .allowEmptyShould(true)
                .check(classes);

        classes()
                .that().resideInAnyPackage(RulePackConfiguration.adapters())
                .and().areAnnotatedWith("org.springframework.web.bind.annotation.RestController")
                .should().haveSimpleNameEndingWith("Controller")
                .because("Web adapters should use Controller suffixes to make request-entry components obvious")
                .allowEmptyShould(true)
                .check(classes);

        classes()
                .that().resideInAnyPackage(RulePackConfiguration.adapters())
                .and().areAnnotatedWith("org.springframework.stereotype.Controller")
                .should().haveSimpleNameEndingWith("Controller")
                .because("Web adapters should use Controller suffixes to make request-entry components obvious")
                .allowEmptyShould(true)
                .check(classes);
    }

    /**
     * Validates that Spring configuration classes use a configuration suffix.
     *
     * <p>Only classes directly annotated with {@code @Configuration} are matched; the
     * {@code @SpringBootApplication} class is only meta-annotated and keeps its own name.
     */
    @Test
    void configurationClassesShouldHaveConfigurationSuffix() {
        Assumptions.assumeTrue(RulePackConfiguration.namingConventionsEnabled(), OPT_IN_MESSAGE);
        Assumptions.assumeFalse(
                RulePackConfiguration.isRuleDisabled("NamingConventionTest.configurationClassesShouldHaveConfigurationSuffix"),
                DISABLED_MESSAGE
        );

        classes()
                .that().areAnnotatedWith("org.springframework.context.annotation.Configuration")
                .should(haveSimpleNameEndingWithOneOf(RulePackConfiguration.configurationSuffixes()))
                .because("Configuration classes wire the application and should carry a configuration suffix so the composition root is recognizable")
                .allowEmptyShould(true)
                .check(classes);
    }

    /**
     * Validates that Spring configuration-properties classes use a properties suffix.
     */
    @Test
    void configurationPropertiesClassesShouldHavePropertiesSuffix() {
        Assumptions.assumeTrue(RulePackConfiguration.namingConventionsEnabled(), OPT_IN_MESSAGE);
        Assumptions.assumeFalse(
                RulePackConfiguration.isRuleDisabled("NamingConventionTest.configurationPropertiesClassesShouldHavePropertiesSuffix"),
                DISABLED_MESSAGE
        );

        classes()
                .that().areAnnotatedWith("org.springframework.boot.context.properties.ConfigurationProperties")
                .should(haveSimpleNameEndingWithOneOf(RulePackConfiguration.configurationPropertiesSuffixes()))
                .because("Configuration-properties classes hold settings bound from outside and should carry a properties suffix so they are not mistaken for wiring")
                .allowEmptyShould(true)
                .check(classes);
    }

    private static ArchCondition<JavaClass> haveSimpleNameEndingWithOneOf(List<String> suffixes) {
        return new ArchCondition<>("have simple name ending with one of " + suffixes) {
            @Override
            public void check(JavaClass javaClass, ConditionEvents events) {
                boolean satisfied = suffixes.stream().anyMatch(javaClass.getSimpleName()::endsWith);
                String message = String.format("Class <%s> does not have simple name ending with one of %s in %s",
                        javaClass.getName(), suffixes, javaClass.getSourceCodeLocation());
                events.add(new SimpleConditionEvent(javaClass, satisfied, message));
            }
        };
    }
}
