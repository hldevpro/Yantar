package dev.alkv.util.exceptions;

import dev.alkv.util.YantarException;

public class BuildException extends YantarException {
    public BuildException(String message) {
        super(message);
    }

    public BuildException(String message, Throwable cause) {
        super(message, cause);
    }
}
