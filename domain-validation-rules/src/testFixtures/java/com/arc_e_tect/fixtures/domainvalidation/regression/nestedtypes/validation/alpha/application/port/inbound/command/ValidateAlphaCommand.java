package com.arc_e_tect.fixtures.domainvalidation.regression.nestedtypes.validation.alpha.application.port.inbound.command;

public final class ValidateAlphaCommand {

    private final String input;

    private ValidateAlphaCommand(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("input cannot be null or empty");
        }
        this.input = input;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String input() {
        return input;
    }

    /**
     * A builder nested in the command shares the command's role, and is mutable by design.
     */
    public static final class Builder {

        private String input;

        private Builder() {
        }

        public Builder input(String input) {
            this.input = input;
            return this;
        }

        public ValidateAlphaCommand build() {
            return new ValidateAlphaCommand(input);
        }
    }
}
