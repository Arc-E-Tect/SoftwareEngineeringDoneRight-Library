package com.arc_e_tect.fixtures.domainvalidation.regression.nestedtypes.validation.alpha.application.port.inbound;

import com.arc_e_tect.fixtures.domainvalidation.regression.nestedtypes.validation.alpha.application.port.inbound.command.ValidateAlphaCommand;
import com.arc_e_tect.fixtures.domainvalidation.regression.nestedtypes.validation.alpha.application.port.inbound.result.ValidateAlphaResult;

public interface ValidateAlphaUseCase {

    ValidateAlphaResult validate(ValidateAlphaCommand command);

    /**
     * A callback nested in the use case shares the use case's role; it is not a use case of its own.
     */
    interface Progress {

        void reached(int percent);
    }
}
