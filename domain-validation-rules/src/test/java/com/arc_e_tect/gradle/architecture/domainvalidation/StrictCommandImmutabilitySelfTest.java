package com.arc_e_tect.gradle.architecture.domainvalidation;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.fields;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks the stricter command rule that the README shows for projects that want the types
 * nested in a command to be immutable too, and that the README shows exactly this rule.
 */
@DisplayName("The stricter command rule in the README")
class StrictCommandImmutabilitySelfTest {

    private static final String START = "// tag::strict-command-rule[]";
    private static final String END = "// end::strict-command-rule[]";

    // tag::strict-command-rule[]
    static final ArchRule commands_and_their_nested_types_are_immutable =
            fields()
                    .that().areDeclaredInClassesThat()
                    .resideInAPackage("..application.port.inbound..command..")
                    .should().beFinal()
                    .because("a command and every type nested in it carry their input unchanged");
    // end::strict-command-rule[]

    @Test
    @DisplayName("reports a builder nested in a command")
    void reportsBuilderNestedInCommand() {
        JavaClasses classes = importFixture("regression.nestedtypes");

        AssertionError error = assertThrows(AssertionError.class,
                () -> commands_and_their_nested_types_are_immutable.check(classes));
        assertTrue(error.getMessage().contains("ValidateAlphaCommand$Builder.input"), error.getMessage());
    }

    @Test
    @DisplayName("passes for immutable commands")
    void passesForImmutableCommands() {
        JavaClasses classes = importFixture("compliant");

        assertDoesNotThrow(() -> commands_and_their_nested_types_are_immutable.check(classes));
    }

    @Test
    @DisplayName("is the rule the README shows")
    void isTheRuleTheReadmeShows() throws IOException {
        String source = Files.readString(
                Path.of("src/test/java/com/arc_e_tect/gradle/architecture/domainvalidation/StrictCommandImmutabilitySelfTest.java"),
                StandardCharsets.UTF_8);
        // The last occurrences are the tag comments; the first are the constants above.
        String rule = normalized(source.substring(source.lastIndexOf(START) + START.length(), source.lastIndexOf(END)));
        String readme = normalized(Files.readString(Path.of("README.adoc"), StandardCharsets.UTF_8));

        assertTrue(readme.contains(rule), "README.adoc must show this rule:\n" + rule);
    }

    private static JavaClasses importFixture(String context) {
        return new ClassFileImporter().importPackages(RuleSelfTestSupport.FIXTURES + "." + context);
    }

    private static String normalized(String text) {
        List<String> lines = text.lines().map(String::strip).filter(line -> !line.isEmpty()).toList();
        return lines.stream().collect(Collectors.joining("\n"));
    }
}
