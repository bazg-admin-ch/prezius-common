package ch.admin.bazg.prezius.common.exceptions;

public class PreziusRuntimeException extends RuntimeException {
    public PreziusRuntimeException(String message) {
        super(message);
    }
    public PreziusRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }
}
