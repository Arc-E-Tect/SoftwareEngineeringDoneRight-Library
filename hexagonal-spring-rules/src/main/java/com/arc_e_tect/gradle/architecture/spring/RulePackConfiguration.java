package com.arc_e_tect.gradle.architecture.spring;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Internal configuration for Spring Hexagonal architecture rule pack tests.
 * 
 * <p>This class provides centralized access to system properties that define architectural
 * package boundaries for Spring applications following the Hexagonal (ports and adapters) pattern.
 * Property names are prefixed with {@code architectureValidator} for consistency with the
 * Architecture Validator plugin configuration.
 * 
 * <p>Supported properties:
 * <ul>
 *   <li>{@code architectureValidator.basePackage} - Root package to validate</li>
 *   <li>{@code architectureValidator.inPorts} - Comma-separated in-port packages</li>
 *   <li>{@code architectureValidator.outPorts} - Comma-separated out-port packages</li>
 *   <li>{@code architectureValidator.domainModel} - Comma-separated domain model packages</li>
 *   <li>{@code architectureValidator.adapters} - Comma-separated adapter packages (legacy aggregate)</li>
 *   <li>{@code architectureValidator.inboundAdapters} - Comma-separated inbound adapter packages, merged with {@code adapters}</li>
 *   <li>{@code architectureValidator.outboundAdapters} - Comma-separated outbound adapter packages, merged with {@code adapters}</li>
 *   <li>{@code architectureValidator.domainServices} - Comma-separated domain service packages</li>
 *   <li>{@code architectureValidator.configurationPackages} - Comma-separated configuration/wiring packages</li>
 *   <li>{@code architectureValidator.frameworkDenylistPackages} - Comma-separated denylisted framework packages</li>
 *   <li>{@code architectureValidator.rules.disabled} - Comma-separated rule identifiers to skip</li>
 *   <li>{@code architectureValidator.namingConventions.enabled} - Enables optional naming convention rules</li>
 *   <li>{@code architectureValidator.namingConventions.configurationSuffixes} - Comma-separated suffixes for
 *       configuration (wiring) classes; defaults to {@code Configuration}</li>
 *   <li>{@code architectureValidator.namingConventions.configurationPropertiesSuffixes} - Comma-separated suffixes
 *       for configuration-properties classes; defaults to {@code Properties}</li>
 * </ul>
 *
 * @since 0.4.0
 */
final class RulePackConfiguration {

    private RulePackConfiguration() {
    }

    static String basePackage() {
        requireConfigured();
        return property("architectureValidator.basePackage", "");
    }

    static String[] inPorts() {
        return packages("architectureValidator.inPorts");
    }

    static String[] outPorts() {
        return packages("architectureValidator.outPorts");
    }

    static String[] domainModel() {
        return packages("architectureValidator.domainModel");
    }

    static String[] adapters() {
        // The Architecture Validator plugin's inboundAdapters/outboundAdapters is the preferred
        // split package layout; architectureValidator.adapters remains a legacy aggregate
        // fallback. Merge all three so this rule pack matches whichever layout a consumer
        // actually configured instead of only recognizing the legacy aggregate property.
        return Stream.of(
                        packages("architectureValidator.adapters"),
                        packages("architectureValidator.inboundAdapters"),
                        packages("architectureValidator.outboundAdapters"))
                .flatMap(Arrays::stream)
                .distinct()
                .toArray(String[]::new);
    }

    static String[] domainServices() {
        return packages("architectureValidator.domainServices");
    }

    static String[] configurationPackages() {
        return packages("architectureValidator.configurationPackages");
    }

    /**
     * Configuration packages, falling back to the Architecture Validator plugin's default.
     *
     * <p>Rules that exempt the composition root use this instead of {@link #configurationPackages()}.
     * When {@code architectureValidator.configurationPackages} is absent or blank (an older plugin or a
     * custom runner), this returns the plugin's convention, {@code ..configuration..}, so the rule does
     * not flag the configuration classes it is meant to exempt.
     *
     * @return the configured packages, never empty
     * @since 2.0.0
     */
    static String[] configurationPackagesOrDefault() {
        String[] configured = configurationPackages();
        return configured.length == 0 ? new String[] {"..configuration.."} : configured;
    }

    static boolean isRuleDisabled(String ruleId) {
        return disabledRules().contains(ruleId);
    }

    static boolean namingConventionsEnabled() {
        return Boolean.parseBoolean(property("architectureValidator.namingConventions.enabled", "false"));
    }

    /**
     * Suffixes a configuration (wiring) class must end with.
     *
     * <p>Read from {@code architectureValidator.namingConventions.configurationSuffixes}. When the
     * property is absent (an Architecture Validator plugin that predates the composition-root naming
     * roles) or blank, this falls back to the plugin's default, {@code Configuration}. The plugin
     * rejects an empty suffix list, so a blank value is never a deliberate "no suffixes".
     *
     * @return the configured suffixes, never empty
     * @since 2.0.0
     */
    static List<String> configurationSuffixes() {
        return suffixes("architectureValidator.namingConventions.configurationSuffixes", "Configuration");
    }

    /**
     * Suffixes a configuration-properties class must end with.
     *
     * <p>Read from {@code architectureValidator.namingConventions.configurationPropertiesSuffixes}. When
     * the property is absent (an Architecture Validator plugin that predates the composition-root naming
     * roles) or blank, this falls back to the plugin's default, {@code Properties}. The plugin rejects an
     * empty suffix list, so a blank value is never a deliberate "no suffixes".
     *
     * @return the configured suffixes, never empty
     * @since 2.0.0
     */
    static List<String> configurationPropertiesSuffixes() {
        return suffixes("architectureValidator.namingConventions.configurationPropertiesSuffixes", "Properties");
    }

    static void requireConfigured() {
        String configuredBasePackage = property("architectureValidator.basePackage", "").trim();

        if (configuredBasePackage.isEmpty()) {
            throw new AssertionError("architectureValidator.basePackage is not set. Configure it via the Architecture Validator plugin's architectureValidator { basePackage = 'com.example.myapp' } extension.");
        }

        if (inPorts().length == 0 && outPorts().length == 0 && domainModel().length == 0) {
            throw new AssertionError("architectureValidator.inPorts, architectureValidator.outPorts, and architectureValidator.domainModel are all empty. Configure at least one of these via the Architecture Validator plugin's architectureValidator { inPorts = 'com.example.myapp.application.port.inbound'; outPorts = 'com.example.myapp.application.port.outbound'; domainModel = 'com.example.myapp.domain.model' } extension.");
        }
    }

    static String[] merge(String[] dynamicPackages, String... fixedPackages) {
        return Stream.concat(Arrays.stream(fixedPackages), Arrays.stream(dynamicPackages))
                .toArray(String[]::new);
    }

    private static String property(String key, String defaultValue) {
        return System.getProperty(key, defaultValue);
    }

    private static String[] packages(String key) {
        List<String> values = Arrays.stream(property(key, "").split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.toList());
        return values.toArray(new String[0]);
    }

    private static List<String> suffixes(String key, String defaultSuffix) {
        List<String> values = Arrays.asList(packages(key));
        return values.isEmpty() ? List.of(defaultSuffix) : List.copyOf(values);
    }

    private static Set<String> disabledRules() {
        return Arrays.stream(property("architectureValidator.rules.disabled", "").split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .collect(Collectors.toSet());
    }
}