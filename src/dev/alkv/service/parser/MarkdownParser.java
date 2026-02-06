package dev.alkv.service.parser;

import org.markdown4j.Markdown4jProcessor;

import dev.alkv.util.exceptions.ParseException;

import java.io.IOException;

public class MarkdownParser implements MarkupParser {
    @Override
    public String parse(String markup) {
        try {
            Markdown4jProcessor mdProcessor = new Markdown4jProcessor();

            return mdProcessor.process(markup);
        }
        catch (IOException e) {
            throw new ParseException("Failed to parse Markdown", e);
        }
    }
}
