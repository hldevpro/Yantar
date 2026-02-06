package dev.alkv.util.exceptions;

import dev.alkv.util.YantarException;

public class ParseException  extends YantarException {

    public ParseException(String message) {
        super(message);
    }

    public ParseException(String message, Throwable ex) {
        super(message, ex);
    }
}
