package ch.admin.bazg.prezius.common.exceptions;

public abstract class PreziusBusinessLogicException extends RuntimeException {

    protected PreziusBusinessLogicException(final String message) {
        super("[BUSINESS_LOGIC] %s".formatted(message));
    }

    protected PreziusBusinessLogicException(final String message, final Throwable cause) {
        super("[BUSINESS_LOGIC] %s".formatted(message), cause);
    }
}
