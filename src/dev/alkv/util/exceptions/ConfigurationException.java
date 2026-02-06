package dev.alkv.util.exceptions;

import dev.alkv.util.YantarException;

public class ConfigurationException extends YantarException {
    public ConfigurationException(String message) {
        super(message);
    }

    public ConfigurationException(String message, Throwable cause) {
        super(message, cause);
    }
}
