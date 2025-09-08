package marda.apps.api_orders_management.business.api.exceptions;

import lombok.Builder;

@Builder
public record ErrorMessage(
        String error,
        String message,
        Integer code
) {
}
