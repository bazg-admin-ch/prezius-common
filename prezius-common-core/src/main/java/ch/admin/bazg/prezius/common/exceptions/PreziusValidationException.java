package ch.admin.bazg.prezius.common.exceptions;

public class PreziusValidationException extends RuntimeException {

    public PreziusValidationException(final String message) {
        super("[VALIDATION] %s".formatted(message));
    }

    public PreziusValidationException(final String message, final Throwable cause) {
        super("[VALIDATION] %s".formatted(message), cause);
    }
}
