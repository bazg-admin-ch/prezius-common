package ch.admin.bazg.prezius.common.exceptions;

public abstract class PreziusAccessDeniedException extends RuntimeException {

    protected PreziusAccessDeniedException(final String message) {
        super("[ACCESS_DENIED] %s".formatted(message));
    }

    protected PreziusAccessDeniedException(final String message, final Throwable cause) {
        super("[ACCESS_DENIED] %s".formatted(message), cause);
    }
}
