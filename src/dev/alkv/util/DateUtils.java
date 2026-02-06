package dev.alkv.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DateUtils {

    private static final DateTimeFormatter ISO_DATE = DateTimeFormatter.ISO_DATE;
    private static final DateTimeFormatter DISPLAY_DATE = DateTimeFormatter.ofPattern("dd MMMM yyyy");

    public static LocalDateTime parseDate(String dateStr) {

        try {
            return LocalDateTime.parse(dateStr, ISO_DATE);
        }
        catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format: " + dateStr);
        }
    }

    public static String formatDate(LocalDate date) {

        return date.format(DISPLAY_DATE);
    }

    public static LocalDate extractDateFromFilename(String filename) {

        Pattern pattern = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})");
        Matcher matcher = pattern.matcher(filename);

        if (matcher.find()) {
            int year = Integer.parseInt(matcher.group(1));
            int month = Integer.parseInt(matcher.group(2));
            int day = Integer.parseInt(matcher.group(3));

            return LocalDate.of(year, month, day);
        }

        throw new IllegalArgumentException("Invalid post filename: " + filename);
    }
}
