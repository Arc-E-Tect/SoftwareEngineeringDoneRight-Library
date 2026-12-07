package com.arc_e_tect.gradle.architecture.spring;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.opentest4j.TestAbortedException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Self-tests for the Spring Hexagonal rule pack.
 *
 * <p>This test suite executes rule classes against in-repo fixture packages to prove
 * that compliant structures pass while targeted violations fail.
 *
 * @since 0.4.0
 */
class RulePackSelfTest {

    private static final String BASE_PACKAGE_KEY = "architectureValidator.basePackage";
    private static final String IN_PORTS_KEY = "architectureValidator.inPorts";
    private static final String OUT_PORTS_KEY = "architectureValidator.outPorts";
    private static final String DOMAIN_MODEL_KEY = "architectureValidator.domainModel";
    private static final String ADAPTERS_KEY = "architectureValidator.adapters";
    private static final String INBOUND_ADAPTERS_KEY = "architectureValidator.inboundAdapters";
    private static final String OUTBOUND_ADAPTERS_KEY = "architectureValidator.outboundAdapters";
    private static final String DOMAIN_SERVICES_KEY = "architectureValidator.domainServices";
    private static final String CONFIGURATION_PACKAGES_KEY = "architectureValidator.configurationPackages";
    private static final String RULES_DISABLED_KEY = "architectureValidator.rules.disabled";
    private static final String NAMING_CONVENTIONS_ENABLED_KEY = "architectureValidator.namingConventions.enabled";
    private static final String CONFIGURATION_SUFFIXES_KEY = "architectureValidator.namingConventions.configurationSuffixes";
    private static final String CONFIGURATION_PROPERTIES_SUFFIXES_KEY = "architectureValidator.namingConventions.configurationPropertiesSuffixes";

    private static final String COMPLIANT_BASE = "com.arc_e_tect.fixtures.compliant";
    private static final String SERVICE_IMPLEMENTS_PORT_BASE = "com.arc_e_tect.fixtures.regression.serviceImplementsPort";

    private static final String SPRING_SERVICES_BASE = "com.arc_e_tect.fixtures.violating.spring.services";
    private static final String SPRING_REPOSITORIES_BASE = "com.arc_e_tect.fixtures.violating.spring.repositories";
    private static final String SPRING_COMPONENTS_BASE = "com.arc_e_tect.fixtures.violating.spring.components";

    private static final String DOMAIN_FRAMEWORK_BASE = "com.arc_e_tect.fixtures.violating.domain.frameworkDependency";
    private static final String DOMAIN_SERVICE_STEREOTYPE_BASE = "com.arc_e_tect.fixtures.violating.domain.applicationServiceStereotype";

    private static final String CYCLE_BASE = "com.arc_e_tect.fixtures.violating.cycle";

    private static final String SPRING_BOOT_APPLICATION_BASE = "com.arc_e_tect.fixtures.regression.springBootApplication";
    private static final String PROPERTIES_NAMED_CONFIGURATION_BASE = "com.arc_e_tect.fixtures.violating.naming.propertiesNamedConfiguration";
    private static final String CONFIGURATION_NAMED_PROPERTIES_BASE = "com.arc_e_tect.fixtures.violating.naming.configurationNamedProperties";
    private static final String CONFIGURATION_WITHOUT_SUFFIX_BASE = "com.arc_e_tect.fixtures.violating.naming.configurationWithoutSuffix";

    private static final String PROPERTIES_DEPENDENCY_BASE = "com.arc_e_tect.fixtures.violating.propertiesDependency";
    private static final String ADAPTER_DEPENDS_ON_PROPERTIES_BASE = PROPERTIES_DEPENDENCY_BASE + ".adapter";
    private static final String DOMAIN_SERVICE_DEPENDS_ON_PROPERTIES_BASE = PROPERTIES_DEPENDENCY_BASE + ".domainService";
    private static final String MAIN_CLASS_DEPENDS_ON_PROPERTIES_BASE = PROPERTIES_DEPENDENCY_BASE + ".mainClass";

    private static final String PROPERTIES_DEPENDENCY_BECAUSE = "Configuration passes plain values into adapters; an adapter that depends on a properties class depends on the composition root and sees every setting in it";

    private static final String CONFIGURATION_BECAUSE = "Configuration classes wire the application and should carry a configuration suffix so the composition root is recognizable";
    private static final String CONFIGURATION_PROPERTIES_BECAUSE = "Configuration-properties classes hold settings bound from outside and should carry a properties suffix so they are not mistaken for wiring";

    private final Map<String, String> originalProperties = new HashMap<>();

    @BeforeEach
    void captureOriginalArchitectureProperties() {
        capture(BASE_PACKAGE_KEY);
        capture(IN_PORTS_KEY);
        capture(OUT_PORTS_KEY);
        capture(DOMAIN_MODEL_KEY);
        capture(ADAPTERS_KEY);
        capture(INBOUND_ADAPTERS_KEY);
        capture(OUTBOUND_ADAPTERS_KEY);
        capture(DOMAIN_SERVICES_KEY);
        capture(CONFIGURATION_PACKAGES_KEY);
        capture(RULES_DISABLED_KEY);
        capture(NAMING_CONVENTIONS_ENABLED_KEY);
        capture(CONFIGURATION_SUFFIXES_KEY);
        capture(CONFIGURATION_PROPERTIES_SUFFIXES_KEY);
    }

    @AfterEach
    void restoreOriginalArchitectureProperties() {
        restore(BASE_PACKAGE_KEY);
        restore(IN_PORTS_KEY);
        restore(OUT_PORTS_KEY);
        restore(DOMAIN_MODEL_KEY);
        restore(ADAPTERS_KEY);
        restore(INBOUND_ADAPTERS_KEY);
        restore(OUTBOUND_ADAPTERS_KEY);
        restore(DOMAIN_SERVICES_KEY);
        restore(CONFIGURATION_PACKAGES_KEY);
        restore(RULES_DISABLED_KEY);
        restore(NAMING_CONVENTIONS_ENABLED_KEY);
        restore(CONFIGURATION_SUFFIXES_KEY);
        restore(CONFIGURATION_PROPERTIES_SUFFIXES_KEY);
    }

    @Test
    void rulePackShouldPassAllCoreRulesWhenFixturesAreCompliant() {
        configure(
                COMPLIANT_BASE,
                COMPLIANT_BASE + ".application.port.inbound..",
                COMPLIANT_BASE + ".application.port.outbound..",
                COMPLIANT_BASE + ".domain.model..",
                COMPLIANT_BASE + ".adapters.web..," + COMPLIANT_BASE + ".adapters.persistence..",
                COMPLIANT_BASE + ".application.service.."
        );
        System.setProperty(CONFIGURATION_PACKAGES_KEY, COMPLIANT_BASE + ".configuration..");

        SpringHexagonalArchitectureTest springRules = new SpringHexagonalArchitectureTest();
        DomainIsolationTest domainRules = new DomainIsolationTest();
        CycleFreedomTest cycleRules = new CycleFreedomTest();

        assertAll(
                () -> assertDoesNotThrow(springRules::servicesShouldNotAccessRepositoriesDirectly),
                () -> assertDoesNotThrow(springRules::repositoriesShouldOnlyBeAccessedViaOutPorts),
                () -> assertDoesNotThrow(springRules::springComponentsShouldFollowHexagonalLayers),
                () -> assertDoesNotThrow(springRules::onlyConfigurationShouldDependOnConfigurationProperties),
                () -> assertDoesNotThrow(domainRules::coreApplicationLayerShouldHaveNoFrameworkDependencies),
                () -> assertDoesNotThrow(domainRules::domainServicesShouldNotCarrySpringStereotypes),
                () -> assertDoesNotThrow(cycleRules::adapterPackagesShouldBeFreeOfCycles),
                () -> assertDoesNotThrow(cycleRules::domainModelShouldBeFreeOfCycles)
        );
    }

    @Test
    void springHexagonalArchitectureShouldPassServicesRuleWhenServiceImplementsItsOwnInPort() {
        configure(
                SERVICE_IMPLEMENTS_PORT_BASE,
                SERVICE_IMPLEMENTS_PORT_BASE + ".application.port.inbound..",
                SERVICE_IMPLEMENTS_PORT_BASE + ".application.port.outbound..",
                SERVICE_IMPLEMENTS_PORT_BASE + ".domain.model..",
                SERVICE_IMPLEMENTS_PORT_BASE + ".adapters..",
                SERVICE_IMPLEMENTS_PORT_BASE + ".application.service.."
        );

        SpringHexagonalArchitectureTest rules = new SpringHexagonalArchitectureTest();

        // Regression test: a @Service implementing its own in-port (the standard Hexagonal
        // pattern) must not be flagged as reaching into a repository/adapter merely because
        // interface implementation is itself a dependency ArchUnit can see. Previously this
        // rule used an allow-list that omitted in-ports, so this exact case failed.
        assertDoesNotThrow(rules::servicesShouldNotAccessRepositoriesDirectly);
    }

    @Test
    void adaptersShouldHonorSplitInboundOutboundAdapterPropertiesWhenLegacyAggregateIsEmpty() {
        // Deliberately leave the legacy ADAPTERS_KEY empty and only configure the split
        // inboundAdapters/outboundAdapters properties, mirroring a consumer who follows the
        // Architecture Validator plugin's preferred split layout without also setting the
        // legacy aggregate. Regression test: RulePackConfiguration.adapters() must honor
        // inboundAdapters/outboundAdapters, not only the legacy aggregate
        // architectureValidator.adapters property.
        System.setProperty(ADAPTERS_KEY, "");
        System.setProperty(INBOUND_ADAPTERS_KEY, "com.example.split.adapters.in..");
        System.setProperty(OUTBOUND_ADAPTERS_KEY, "com.example.split.adapters.out..");

        assertArrayEquals(
                new String[] {"com.example.split.adapters.in..", "com.example.split.adapters.out.."},
                RulePackConfiguration.adapters());
    }

    @Test
    void cycleFreedomTestShouldFailAdapterRuleWhenAdapterPackagesFormACycle() {
        configure(
                CYCLE_BASE,
                CYCLE_BASE + ".application.port.inbound..",
                CYCLE_BASE + ".application.port.outbound..",
                CYCLE_BASE + ".domain.model..",
                // Deliberately a floating "..X.." wildcard, not anchored to CYCLE_BASE like the
                // other fixture configuration in this file: this matches how the real Architecture
                // Validator plugin sends its default adapters pattern (e.g. "..adapter..",
                // "..adapters.."). An anchored, fully-qualified value would not exercise the
                // leading-".." handling this test is targeting.
                "..adapters..",
                CYCLE_BASE + ".application.service.."
        );

        CycleFreedomTest rules = new CycleFreedomTest();

        // Regression test for a bug where CycleFreedomTest stripped the leading ".." from
        // configured package roots before building the ArchUnit slice pattern, anchoring it to
        // the start of the fully-qualified class name so nested packages (the normal case, as
        // exercised here by a base package several segments deep) never matched and the check
        // passed vacuously regardless of real cycles.
        assertThrows(AssertionError.class, rules::adapterPackagesShouldBeFreeOfCycles);
    }

    @Test
    void springHexagonalArchitectureShouldFailServicesRuleWhenServiceDependsOnRepository() {
        configure(
                SPRING_SERVICES_BASE,
                SPRING_SERVICES_BASE + ".application.port.inbound..",
                SPRING_SERVICES_BASE + ".application.port.outbound..",
                SPRING_SERVICES_BASE + ".domain.model..",
                SPRING_SERVICES_BASE + ".adapters..",
                SPRING_SERVICES_BASE + ".application.service.."
        );

        SpringHexagonalArchitectureTest rules = new SpringHexagonalArchitectureTest();

        assertThrows(AssertionError.class, rules::servicesShouldNotAccessRepositoriesDirectly);
        assertDoesNotThrow(rules::repositoriesShouldOnlyBeAccessedViaOutPorts);
        assertDoesNotThrow(rules::springComponentsShouldFollowHexagonalLayers);
    }

    @Test
    void springHexagonalArchitectureShouldFailRepositoryAccessRuleWhenRepositoryIsUsedOutsideAllowedLayers() {
        configure(
                SPRING_REPOSITORIES_BASE,
                SPRING_REPOSITORIES_BASE + ".application.port.inbound..",
                SPRING_REPOSITORIES_BASE + ".application.port.outbound..",
                SPRING_REPOSITORIES_BASE + ".domain.model..",
                SPRING_REPOSITORIES_BASE + ".adapters..",
                SPRING_REPOSITORIES_BASE + ".application.service.."
        );

        SpringHexagonalArchitectureTest rules = new SpringHexagonalArchitectureTest();

        assertDoesNotThrow(rules::servicesShouldNotAccessRepositoriesDirectly);
        assertThrows(AssertionError.class, rules::repositoriesShouldOnlyBeAccessedViaOutPorts);
        assertDoesNotThrow(rules::springComponentsShouldFollowHexagonalLayers);
    }

    @Test
    void springHexagonalArchitectureShouldFailComponentLayerRuleWhenComponentIsOutsideHexagonalPackages() {
        configure(
                SPRING_COMPONENTS_BASE,
                SPRING_COMPONENTS_BASE + ".application.port.inbound..",
                SPRING_COMPONENTS_BASE + ".application.port.outbound..",
                SPRING_COMPONENTS_BASE + ".domain.model..",
                SPRING_COMPONENTS_BASE + ".adapters..",
                SPRING_COMPONENTS_BASE + ".application.service.."
        );

        SpringHexagonalArchitectureTest rules = new SpringHexagonalArchitectureTest();

        assertDoesNotThrow(rules::servicesShouldNotAccessRepositoriesDirectly);
        assertDoesNotThrow(rules::repositoriesShouldOnlyBeAccessedViaOutPorts);
        assertThrows(AssertionError.class, rules::springComponentsShouldFollowHexagonalLayers);
    }

    @Test
    void domainIsolationShouldFailFrameworkDependencyRuleWhenDomainUsesSpringTypes() {
        configure(
                DOMAIN_FRAMEWORK_BASE,
                DOMAIN_FRAMEWORK_BASE + ".application.port.inbound..",
                DOMAIN_FRAMEWORK_BASE + ".application.port.outbound..",
                DOMAIN_FRAMEWORK_BASE + ".domain.model..",
                DOMAIN_FRAMEWORK_BASE + ".adapters..",
                DOMAIN_FRAMEWORK_BASE + ".application.service.."
        );

        DomainIsolationTest baselineRules = new DomainIsolationTest();
        assertDoesNotThrow(baselineRules::coreApplicationLayerShouldHaveNoFrameworkDependencies);
        assertDoesNotThrow(baselineRules::domainServicesShouldNotCarrySpringStereotypes);

        configure(
                DOMAIN_FRAMEWORK_BASE,
                DOMAIN_FRAMEWORK_BASE + ".application.port.inbound..",
                DOMAIN_FRAMEWORK_BASE + ".application.port.outbound..",
                DOMAIN_FRAMEWORK_BASE + ".domain.framework..",
                DOMAIN_FRAMEWORK_BASE + ".adapters..",
                DOMAIN_FRAMEWORK_BASE + ".application.service.."
        );

        DomainIsolationTest violatingRules = new DomainIsolationTest();

        assertThrows(AssertionError.class, violatingRules::coreApplicationLayerShouldHaveNoFrameworkDependencies);
        assertDoesNotThrow(violatingRules::domainServicesShouldNotCarrySpringStereotypes);
    }

    @Test
    void domainIsolationShouldPassFrameworkDependencyRuleWhenNoClassesResideInDomainPackages() {
        // Regression test: this was the only rule in the pack without allowEmptyShould(true), so a
        // project whose domain model and domain services packages contain no classes failed with
        // ArchUnit's "failed to check any classes" error instead of passing, like every other rule.
        configure(
                COMPLIANT_BASE,
                COMPLIANT_BASE + ".application.port.inbound..",
                COMPLIANT_BASE + ".application.port.outbound..",
                COMPLIANT_BASE + ".domain.nonexistent..",
                COMPLIANT_BASE + ".adapters..",
                COMPLIANT_BASE + ".application.nonexistent.."
        );

        DomainIsolationTest rules = new DomainIsolationTest();

        assertDoesNotThrow(rules::coreApplicationLayerShouldHaveNoFrameworkDependencies);
    }

    @Test
    void domainIsolationShouldFailServiceStereotypeRuleWhenDomainServiceIsAnnotatedWithService() {
        configure(
                DOMAIN_SERVICE_STEREOTYPE_BASE,
                DOMAIN_SERVICE_STEREOTYPE_BASE + ".application.port.inbound..",
                DOMAIN_SERVICE_STEREOTYPE_BASE + ".application.port.outbound..",
                DOMAIN_SERVICE_STEREOTYPE_BASE + ".domain.model..",
                DOMAIN_SERVICE_STEREOTYPE_BASE + ".adapters..",
                DOMAIN_SERVICE_STEREOTYPE_BASE + ".application.service.."
        );

        DomainIsolationTest rules = new DomainIsolationTest();

        // A domain service annotated with @Service is now caught by both rules: the framework
        // denylist check (an annotation is itself a dependency ArchUnit can see) and the
        // dedicated stereotype check. That's intentional defense-in-depth, not a bug.
        assertThrows(AssertionError.class, rules::coreApplicationLayerShouldHaveNoFrameworkDependencies);
        assertThrows(AssertionError.class, rules::domainServicesShouldNotCarrySpringStereotypes);
    }

    @Test
    void namingConventionsShouldPassConfigurationRulesWhenFixturesAreCompliant() {
        configureNaming(COMPLIANT_BASE);

        NamingConventionTest rules = new NamingConventionTest();

        assertAll(
                () -> assertDoesNotThrow(rules::configurationClassesShouldHaveConfigurationSuffix),
                () -> assertDoesNotThrow(rules::configurationPropertiesClassesShouldHavePropertiesSuffix)
        );
    }

    @Test
    void namingConventionsShouldNotMatchClassesThatAreOnlyMetaAnnotatedWithConfiguration() {
        // @SpringBootApplication carries @Configuration only as a meta-annotation (via
        // @SpringBootConfiguration). The application class is not a configuration class in
        // the composition-root sense, so its "Application" suffix must not be flagged.
        configureNaming(SPRING_BOOT_APPLICATION_BASE);

        NamingConventionTest rules = new NamingConventionTest();

        assertDoesNotThrow(rules::configurationClassesShouldHaveConfigurationSuffix);
    }

    @Test
    void namingConventionsShouldFailPropertiesRuleWhenPropertiesClassIsNamedConfiguration() {
        configureNaming(PROPERTIES_NAMED_CONFIGURATION_BASE);

        NamingConventionTest rules = new NamingConventionTest();

        assertDoesNotThrow(rules::configurationClassesShouldHaveConfigurationSuffix);
        assertViolation(
                rules::configurationPropertiesClassesShouldHavePropertiesSuffix,
                PROPERTIES_NAMED_CONFIGURATION_BASE + ".configuration.MailConfiguration",
                "[Properties]",
                CONFIGURATION_PROPERTIES_BECAUSE);
    }

    @Test
    void namingConventionsShouldFailConfigurationRuleWhenConfigurationClassIsNamedProperties() {
        configureNaming(CONFIGURATION_NAMED_PROPERTIES_BASE);

        NamingConventionTest rules = new NamingConventionTest();

        assertDoesNotThrow(rules::configurationPropertiesClassesShouldHavePropertiesSuffix);
        assertViolation(
                rules::configurationClassesShouldHaveConfigurationSuffix,
                CONFIGURATION_NAMED_PROPERTIES_BASE + ".configuration.MailProperties",
                "[Configuration]",
                CONFIGURATION_BECAUSE);
    }

    @Test
    void namingConventionsShouldFailConfigurationRuleWhenConfigurationClassHasNoConventionalSuffix() {
        configureNaming(CONFIGURATION_WITHOUT_SUFFIX_BASE);

        NamingConventionTest rules = new NamingConventionTest();

        assertDoesNotThrow(rules::configurationPropertiesClassesShouldHavePropertiesSuffix);
        assertViolation(
                rules::configurationClassesShouldHaveConfigurationSuffix,
                CONFIGURATION_WITHOUT_SUFFIX_BASE + ".configuration.MailWiring",
                "[Configuration]",
                CONFIGURATION_BECAUSE);
    }

    @Test
    void namingConventionsShouldHonorCustomConfigurationSuffixes() {
        System.setProperty(CONFIGURATION_SUFFIXES_KEY, "Config, Wiring");

        configureNaming(CONFIGURATION_WITHOUT_SUFFIX_BASE);
        assertDoesNotThrow(new NamingConventionTest()::configurationClassesShouldHaveConfigurationSuffix);

        configureNaming(COMPLIANT_BASE);
        assertViolation(
                new NamingConventionTest()::configurationClassesShouldHaveConfigurationSuffix,
                COMPLIANT_BASE + ".configuration.ApplicationConfiguration",
                "[Config, Wiring]",
                CONFIGURATION_BECAUSE);
    }

    @Test
    void namingConventionsShouldHonorCustomConfigurationPropertiesSuffixes() {
        System.setProperty(CONFIGURATION_PROPERTIES_SUFFIXES_KEY, "Settings,Configuration");

        configureNaming(PROPERTIES_NAMED_CONFIGURATION_BASE);
        assertDoesNotThrow(new NamingConventionTest()::configurationPropertiesClassesShouldHavePropertiesSuffix);

        configureNaming(COMPLIANT_BASE);
        assertViolation(
                new NamingConventionTest()::configurationPropertiesClassesShouldHavePropertiesSuffix,
                COMPLIANT_BASE + ".configuration.OrderProperties",
                "[Settings, Configuration]",
                CONFIGURATION_PROPERTIES_BECAUSE);
    }

    @Test
    void namingConventionsShouldFallBackToDefaultSuffixesWhenPropertiesAreAbsent() {
        // An Architecture Validator plugin older than the composition-root naming roles does
        // not pass these properties; the rule pack must then apply the plugin's defaults.
        System.clearProperty(CONFIGURATION_SUFFIXES_KEY);
        System.clearProperty(CONFIGURATION_PROPERTIES_SUFFIXES_KEY);

        assertEquals(List.of("Configuration"), RulePackConfiguration.configurationSuffixes());
        assertEquals(List.of("Properties"), RulePackConfiguration.configurationPropertiesSuffixes());

        configureNaming(CONFIGURATION_WITHOUT_SUFFIX_BASE);
        assertViolation(
                new NamingConventionTest()::configurationClassesShouldHaveConfigurationSuffix,
                CONFIGURATION_WITHOUT_SUFFIX_BASE + ".configuration.MailWiring",
                "[Configuration]",
                CONFIGURATION_BECAUSE);

        configureNaming(PROPERTIES_NAMED_CONFIGURATION_BASE);
        assertViolation(
                new NamingConventionTest()::configurationPropertiesClassesShouldHavePropertiesSuffix,
                PROPERTIES_NAMED_CONFIGURATION_BASE + ".configuration.MailConfiguration",
                "[Properties]",
                CONFIGURATION_PROPERTIES_BECAUSE);
    }

    @Test
    void namingConventionsShouldFallBackToDefaultSuffixesWhenPropertiesAreBlank() {
        // The plugin rejects an empty suffix list, so a blank value can only come from a
        // misconfigured runner; an empty list would flag every annotated class.
        System.setProperty(CONFIGURATION_SUFFIXES_KEY, " ");
        System.setProperty(CONFIGURATION_PROPERTIES_SUFFIXES_KEY, " , ");

        assertEquals(List.of("Configuration"), RulePackConfiguration.configurationSuffixes());
        assertEquals(List.of("Properties"), RulePackConfiguration.configurationPropertiesSuffixes());
    }

    @Test
    void namingConventionsShouldSkipConfigurationRulesWhenNamingConventionsAreNotEnabled() {
        configureNaming(CONFIGURATION_WITHOUT_SUFFIX_BASE);
        System.clearProperty(NAMING_CONVENTIONS_ENABLED_KEY);

        NamingConventionTest rules = new NamingConventionTest();

        assertThrows(TestAbortedException.class, rules::configurationClassesShouldHaveConfigurationSuffix);
        assertThrows(TestAbortedException.class, rules::configurationPropertiesClassesShouldHavePropertiesSuffix);
    }

    @Test
    void namingConventionsShouldSkipConfigurationRulesWhenDisabled() {
        configureNaming(CONFIGURATION_WITHOUT_SUFFIX_BASE);
        System.setProperty(RULES_DISABLED_KEY,
                "NamingConventionTest.configurationClassesShouldHaveConfigurationSuffix,"
                        + "NamingConventionTest.configurationPropertiesClassesShouldHavePropertiesSuffix");

        NamingConventionTest rules = new NamingConventionTest();

        assertThrows(TestAbortedException.class, rules::configurationClassesShouldHaveConfigurationSuffix);
        assertThrows(TestAbortedException.class, rules::configurationPropertiesClassesShouldHavePropertiesSuffix);
    }

    @Test
    void propertiesDependencyRuleShouldFailWhenAdapterDependsOnPropertiesClass() {
        configureWithConfigurationPackages(ADAPTER_DEPENDS_ON_PROPERTIES_BASE);

        assertDependencyViolation(
                new SpringHexagonalArchitectureTest()::onlyConfigurationShouldDependOnConfigurationProperties,
                ADAPTER_DEPENDS_ON_PROPERTIES_BASE + ".adapters.persistence.OrderRepositoryAdapter",
                ADAPTER_DEPENDS_ON_PROPERTIES_BASE + ".configuration.OrderProperties");
    }

    @Test
    void propertiesDependencyRuleShouldFailWhenDomainServiceDependsOnPropertiesClass() {
        configureWithConfigurationPackages(DOMAIN_SERVICE_DEPENDS_ON_PROPERTIES_BASE);

        assertDependencyViolation(
                new SpringHexagonalArchitectureTest()::onlyConfigurationShouldDependOnConfigurationProperties,
                DOMAIN_SERVICE_DEPENDS_ON_PROPERTIES_BASE + ".application.service.OrderPolicyService",
                DOMAIN_SERVICE_DEPENDS_ON_PROPERTIES_BASE + ".configuration.OrderProperties");
    }

    @Test
    void propertiesDependencyRuleShouldFailWhenMainClassOutsideConfigurationPackagesReferencesPropertiesClass() {
        // Deliberately no exemption for @SpringBootApplication: the composition root is defined by
        // package. Move @EnableConfigurationProperties to a configuration class or use
        // @ConfigurationPropertiesScan instead.
        configureWithConfigurationPackages(MAIN_CLASS_DEPENDS_ON_PROPERTIES_BASE);

        assertDependencyViolation(
                new SpringHexagonalArchitectureTest()::onlyConfigurationShouldDependOnConfigurationProperties,
                MAIN_CLASS_DEPENDS_ON_PROPERTIES_BASE + ".OrderApplication",
                MAIN_CLASS_DEPENDS_ON_PROPERTIES_BASE + ".configuration.OrderProperties");
    }

    @Test
    void propertiesDependencyRuleShouldFallBackToDefaultConfigurationPackagesWhenPropertyIsAbsent() {
        // An older plugin or a custom runner may not pass configurationPackages; the rule then
        // exempts the plugin's default composition root instead of flagging the configuration itself.
        configureWithConfigurationPackages(COMPLIANT_BASE);
        System.clearProperty(CONFIGURATION_PACKAGES_KEY);

        assertArrayEquals(new String[] {"..configuration.."}, RulePackConfiguration.configurationPackagesOrDefault());
        assertDoesNotThrow(new SpringHexagonalArchitectureTest()::onlyConfigurationShouldDependOnConfigurationProperties);

        configureWithConfigurationPackages(ADAPTER_DEPENDS_ON_PROPERTIES_BASE);
        System.clearProperty(CONFIGURATION_PACKAGES_KEY);

        assertDependencyViolation(
                new SpringHexagonalArchitectureTest()::onlyConfigurationShouldDependOnConfigurationProperties,
                ADAPTER_DEPENDS_ON_PROPERTIES_BASE + ".adapters.persistence.OrderRepositoryAdapter",
                ADAPTER_DEPENDS_ON_PROPERTIES_BASE + ".configuration.OrderProperties");
    }

    @Test
    void propertiesDependencyRuleShouldFallBackToDefaultConfigurationPackagesWhenPropertyIsBlank() {
        System.setProperty(CONFIGURATION_PACKAGES_KEY, " , ");

        assertArrayEquals(new String[] {"..configuration.."}, RulePackConfiguration.configurationPackagesOrDefault());
    }

    @Test
    void propertiesDependencyRuleShouldBeSkippedWhenDisabled() {
        configureWithConfigurationPackages(ADAPTER_DEPENDS_ON_PROPERTIES_BASE);
        System.setProperty(RULES_DISABLED_KEY, "SpringHexagonalArchitectureTest.onlyConfigurationShouldDependOnConfigurationProperties");

        SpringHexagonalArchitectureTest rules = new SpringHexagonalArchitectureTest();

        assertThrows(TestAbortedException.class, rules::onlyConfigurationShouldDependOnConfigurationProperties);
    }

    private void configureWithConfigurationPackages(String basePackage) {
        configure(
                basePackage,
                basePackage + ".application.port.inbound..",
                basePackage + ".application.port.outbound..",
                basePackage + ".domain.model..",
                basePackage + ".adapters..",
                basePackage + ".application.service.."
        );
        System.setProperty(CONFIGURATION_PACKAGES_KEY, basePackage + ".configuration..");
    }

    private static void assertDependencyViolation(Runnable rule, String violatingClass, String propertiesClass) {
        String message = assertThrows(AssertionError.class, rule::run).getMessage();

        assertAll(
                () -> assertTrue(message.contains("<" + violatingClass),
                        () -> "Violating class " + violatingClass + " missing from:\n" + message),
                () -> assertTrue(message.contains("<" + propertiesClass + ">"),
                        () -> "Properties class " + propertiesClass + " missing from:\n" + message),
                () -> assertTrue(message.contains("because " + PROPERTIES_DEPENDENCY_BECAUSE),
                        () -> "Because clause missing from:\n" + message)
        );
    }

    private void configureNaming(String basePackage) {
        configure(
                basePackage,
                basePackage + ".application.port.inbound..",
                basePackage + ".application.port.outbound..",
                basePackage + ".domain.model..",
                basePackage + ".adapters..",
                basePackage + ".application.service.."
        );
        System.setProperty(NAMING_CONVENTIONS_ENABLED_KEY, "true");
    }

    private static void assertViolation(
            Runnable rule,
            String violatingClass,
            String expectedSuffixes,
            String because
    ) {
        String message = assertThrows(AssertionError.class, rule::run).getMessage();

        assertAll(
                () -> assertTrue(message.contains("Class <" + violatingClass + "> does not have simple name ending with one of " + expectedSuffixes),
                        () -> "Violation for " + violatingClass + " with suffixes " + expectedSuffixes + " missing from:\n" + message),
                () -> assertTrue(message.contains("because " + because),
                        () -> "Because clause missing from:\n" + message)
        );
    }

    private void capture(String key) {
        originalProperties.put(key, System.getProperty(key));
    }

    private void restore(String key) {
        String value = originalProperties.get(key);
        if (value == null) {
            System.clearProperty(key);
            return;
        }
        System.setProperty(key, value);
    }

    private void configure(
            String basePackage,
            String inPorts,
            String outPorts,
            String domainModel,
            String adapters,
            String domainServices
    ) {
        System.setProperty(BASE_PACKAGE_KEY, basePackage);
        System.setProperty(IN_PORTS_KEY, inPorts);
        System.setProperty(OUT_PORTS_KEY, outPorts);
        System.setProperty(DOMAIN_MODEL_KEY, domainModel);
        System.setProperty(ADAPTERS_KEY, adapters);
        System.setProperty(DOMAIN_SERVICES_KEY, domainServices);
    }
}
