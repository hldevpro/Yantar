package dev.alkv.util;

public class LoggerFactory {
    public static org.slf4j.Logger getLog(Class<?> clazz) {

        return org.slf4j.LoggerFactory.getLogger(clazz);
    }
}
