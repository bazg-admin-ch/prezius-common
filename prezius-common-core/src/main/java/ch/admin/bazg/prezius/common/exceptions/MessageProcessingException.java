package ch.admin.bazg.prezius.common.exceptions;

import ch.admin.bit.jeap.messaging.avro.errorevent.MessageHandlerExceptionInformation;
import lombok.Getter;

import java.io.PrintWriter;
import java.io.StringWriter;

@Getter
public class MessageProcessingException extends PreziusRuntimeException implements MessageHandlerExceptionInformation {
    private final String errorCode;
    private final Temporality temporality;
    private final String description;
    private final String stackTraceAsString;

    public MessageProcessingException(String message, Temporality temporality) {
        super(message);
        this.temporality = temporality;
        this.errorCode = "unknown";
        this.stackTraceAsString = null;
        this.description = null;
    }

    public MessageProcessingException(String message, Temporality temporality, Exception ex) {
        super(message, ex);
        this.temporality = temporality;
        this.errorCode = "unknown";
        this.stackTraceAsString = null;
        this.description = null;
    }

    public MessageProcessingException(String message, Temporality temporality, Exception ex, String errorCode, String description) {
        super(message, ex);
        this.temporality = temporality;
        this.errorCode = errorCode;
        this.stackTraceAsString = this.getStackTraceAsString();
        this.description = description;
    }

    @Override
    public String getStackTraceAsString() {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        this.printStackTrace(pw);
        return sw.toString();
    }
}
