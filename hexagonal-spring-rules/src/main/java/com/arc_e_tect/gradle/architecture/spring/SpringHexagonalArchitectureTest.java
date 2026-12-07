package com.arc_e_tect.gradle.architecture.spring;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

/**
 * Spring Hexagonal architecture validation rules.
 * 
 * <p>This rule class enforces architectural constraints for Spring applications that follow
 * the Hexagonal (ports and adapters) pattern. It validates that Spring-specific components
 * (controllers, services, repositories) respect the boundaries between application layers
 * (in-ports, out-ports, domain model, adapters, domain services).
 * 
 * <p>Rules validate:
 * <ul>
 *   <li>Services do not directly access repositories (must use out-ports)</li>
 *   <li>Repositories are only accessed through out-ports</li>
 *   <li>Spring components reside in appropriate Hexagonal layers</li>
 *   <li>Only configuration depends on {@code @ConfigurationProperties} classes</li>
 * </ul>
 * 
 * <p>This class is discovered and included in the rule-pack suite by the Architecture Validator
 * plugin. Each test method defines a separate validation rule.
 * 
 * @see RulePackConfiguration
 * @since 0.4.0
 */
class SpringHexagonalArchitectureTest {

    private final JavaClasses classes = new ClassFileImporter()
            .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
            .importPackages(RulePackConfiguration.basePackage());

    private String[] mergeAll(String[] first, String[] second, String[] third, String... fixed) {
        String[] merged = RulePackConfiguration.merge(first, fixed);
        merged = RulePackConfiguration.merge(second, merged);
        return RulePackConfiguration.merge(third, merged);
    }

    private String[] mergeAll(String[] first, String[] second, String... fixed) {
        String[] merged = RulePackConfiguration.merge(first, fixed);
        return RulePackConfiguration.merge(second, merged);
    }

    /**
     * Validates that Spring services do not directly access repositories or adapters.
     *
     * <p>Services must communicate with external systems through out-ports only.
     * Direct repository access couples the business logic to persistence details
     * and prevents flexibility in choosing adapter implementations.
     *
     * <p>This is a deny-list check on the adapter packages specifically, rather than an
     * allow-list of every legitimate dependency: a {@code @Service} implementing its own
     * in-port (the standard Hexagonal pattern) is a real dependency ArchUnit can see, and an
     * allow-list would have to special-case it. The actual concern is adapter/repository
     * access, so only that is checked.
     */
    @Test
    void servicesShouldNotAccessRepositoriesDirectly() {
        Assumptions.assumeFalse(
                RulePackConfiguration.isRuleDisabled("SpringHexagonalArchitectureTest.servicesShouldNotAccessRepositoriesDirectly"),
                "Rule disabled via architectureValidator.rules.disabled"
        );
        noClasses()
                .that().areAnnotatedWith("org.springframework.stereotype.Service")
                .should().dependOnClassesThat()
                .resideInAnyPackage(RulePackConfiguration.adapters())
                .because("Spring services should not access repositories directly; use out-ports instead")
                .allowEmptyShould(true)
                .check(classes);
    }

    /**
     * Validates that Spring repositories are only accessed through out-ports.
     * 
     * <p>Repositories are adapters that implement out-port interfaces. Direct
     * repository access from other code violates the Hexagonal pattern and
     * creates unwanted coupling to persistence infrastructure.
     */
    @Test
    void repositoriesShouldOnlyBeAccessedViaOutPorts() {
        Assumptions.assumeFalse(
                RulePackConfiguration.isRuleDisabled("SpringHexagonalArchitectureTest.repositoriesShouldOnlyBeAccessedViaOutPorts"),
                "Rule disabled via architectureValidator.rules.disabled"
        );
        classes()
                .that().areAnnotatedWith("org.springframework.stereotype.Repository")
                .should().onlyBeAccessed().byClassesThat()
                .resideInAnyPackage(mergeAll(
                        RulePackConfiguration.outPorts(),
                        RulePackConfiguration.adapters(),
                        "..configuration.."))
                .because("Spring repositories should only be accessed via out-ports")
                .allowEmptyShould(true)
                .check(classes);
    }

    /**
     * Validates that Spring components reside in appropriate Hexagonal layers.
     * 
     * <p>Components must be located in domain services, domain model,
     * or adapter packages. Components outside these layers indicate misplaced
     * business logic or infrastructure concerns.
     */
    @Test
    void springComponentsShouldFollowHexagonalLayers() {
        Assumptions.assumeFalse(
                RulePackConfiguration.isRuleDisabled("SpringHexagonalArchitectureTest.springComponentsShouldFollowHexagonalLayers"),
                "Rule disabled via architectureValidator.rules.disabled"
        );
        classes()
                .that().areAnnotatedWith("org.springframework.stereotype.Component")
                .or().areAnnotatedWith("org.springframework.stereotype.Service")
                .or().areAnnotatedWith("org.springframework.stereotype.Repository")
                .should().resideInAnyPackage(mergeAll(
                        RulePackConfiguration.domainServices(),
                        RulePackConfiguration.domainModel(),
                        RulePackConfiguration.adapters()))
                .because("Spring components should follow Hexagonal layers")
                .allowEmptyShould(true)
                .check(classes);
    }

    /**
     * Validates that only the composition root depends on configuration-properties classes.
     *
     * <p>A {@code @ConfigurationProperties} class is the composition root's view of external settings.
     * A class outside the configuration packages that depends on it depends on the composition root,
     * and sees every setting in it while it needs only one. Configuration passes plain values instead.
     *
     * <p>Classes nested in a properties class reside in the configuration packages and are exempt.
     * There is deliberately no exemption for the {@code @SpringBootApplication} class: move
     * {@code @EnableConfigurationProperties} to a configuration class, or use
     * {@code @ConfigurationPropertiesScan}. The annotation is referenced by name, so this rule pack does
     * not depend on Spring Boot.
     *
     * @since 2.0.0
     */
    @Test
    void onlyConfigurationShouldDependOnConfigurationProperties() {
        Assumptions.assumeFalse(
                RulePackConfiguration.isRuleDisabled("SpringHexagonalArchitectureTest.onlyConfigurationShouldDependOnConfigurationProperties"),
                "Rule disabled via architectureValidator.rules.disabled"
        );
        noClasses()
                .that().resideOutsideOfPackages(RulePackConfiguration.configurationPackagesOrDefault())
                .should().dependOnClassesThat()
                .areAnnotatedWith("org.springframework.boot.context.properties.ConfigurationProperties")
                .because("Configuration passes plain values into adapters; an adapter that depends on a properties class depends on the composition root and sees every setting in it")
                .allowEmptyShould(true)
                .check(classes);
    }
}
