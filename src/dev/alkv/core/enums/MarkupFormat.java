package dev.alkv.core.enums;

import dev.alkv.util.exceptions.ParseException;

public enum MarkupFormat {
    MARKDOWN("md", "mkd", "markdown");

    public final String[] extensions;

    MarkupFormat(String... extensions) {
        this.extensions = extensions;
    }

    public static MarkupFormat fromExtension(String extension) {
        for (MarkupFormat format : MarkupFormat.values()) {
            for(final String ext : format.extensions) {
                if (extension.equalsIgnoreCase(ext))
                    return format;
            }
        }

        throw new ParseException("Unknown file extension: " + extension);
    }
}
