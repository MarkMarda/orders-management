package marda.apps.api_orders_management.business.api.exceptions;

public record ValidationError(String field, String message) {
}
