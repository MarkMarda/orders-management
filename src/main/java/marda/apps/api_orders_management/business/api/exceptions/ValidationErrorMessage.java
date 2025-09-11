package marda.apps.api_orders_management.business.api.exceptions;

import java.util.List;

public record ValidationErrorMessage(
        String message,
        List<ValidationError> errors
) {
}
