package ch.admin.bazg.prezius.common.exceptions;

public class PreziusNotFoundException extends RuntimeException {

    public PreziusNotFoundException(final String message) {
        super("[NOT_FOUND] %s".formatted(message));
    }

    public PreziusNotFoundException(final String message, final Throwable cause) {
        super("[NOT_FOUND] %s".formatted(message), cause);
    }
}
