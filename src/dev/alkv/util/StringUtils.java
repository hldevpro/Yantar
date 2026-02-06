package dev.alkv.util;

public class StringUtils {
    public static String normalize(String text) {

        return text.toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
    }

    public static String truncate(String text, int maxLength) {

        if (text.length() <= maxLength) {
            return text;
        }

        return text.substring(0, maxLength) + "...";
    }

    public static boolean isEmpty(String str) {

        return str == null || str.trim().isEmpty();
    }
}
