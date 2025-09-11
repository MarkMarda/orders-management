package marda.apps.api_orders_management.business.api.exceptions;

public class NotFoundException extends RuntimeException {
    private static final String DESCRIPTION = "Not Found Exception";

    public NotFoundException(String message) {
        super(DESCRIPTION + "." + message);
    }
}
