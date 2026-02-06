package dev.alkv.service.parser;

import dev.alkv.core.enums.MarkupFormat;
import org.springframework.stereotype.Service;

import javax.inject.Inject;

@Service
public class MarkupParserFactory {
    private final MarkdownParser markdownParser;

    @Inject
    public MarkupParserFactory(MarkdownParser markdownParser) {
        this.markdownParser = markdownParser;
    }

    public MarkupParser getParser(MarkupFormat format) {
        switch (format) {
            case MARKDOWN:
                return markdownParser;
            default:
                throw new IllegalArgumentException("Unsupported format: " + format);
        }
    }
}
