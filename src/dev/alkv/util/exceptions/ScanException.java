package dev.alkv.util.exceptions;

import dev.alkv.util.YantarException;

public class ScanException extends YantarException {

    public ScanException(String message, Throwable ex) {
        super(message, ex);
    }
}
