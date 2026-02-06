package dev.alkv.util;

public class YantarException extends RuntimeException {
    public YantarException(String message) {
        super(message);
    }

    public YantarException(String message, Throwable cause) {
        super(message, cause);
    }
}
