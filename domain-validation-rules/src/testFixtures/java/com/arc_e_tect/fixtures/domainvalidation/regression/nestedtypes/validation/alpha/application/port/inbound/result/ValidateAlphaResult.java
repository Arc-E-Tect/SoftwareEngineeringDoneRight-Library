package com.arc_e_tect.fixtures.domainvalidation.regression.nestedtypes.validation.alpha.application.port.inbound.result;

public sealed interface ValidateAlphaResult permits ValidateAlphaResult.Checked, ValidateAlphaResult.Refused {

    record Checked(boolean valid) implements ValidateAlphaResult {
    }

    record Refused(String reason) implements ValidateAlphaResult {
    }
}
