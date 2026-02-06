package dev.alkv.service.parser;

import dev.alkv.core.domain.Content;
import dev.alkv.core.domain.ContentMetadata;
import dev.alkv.core.domain.Page;
import dev.alkv.core.domain.Post;
import dev.alkv.core.enums.MarkupFormat;
import dev.alkv.infrastructure.scanner.SourceFile;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static dev.alkv.service.parser.FrontMatterParser.FrontMatterResult;
import static dev.alkv.util.DateUtils.extractDateFromFilename;

@Service
public class ContentParserService {
    private final MarkupParserFactory markupParserFactory;
    private final FrontMatterParser frontMatterParser;

    @Inject
    public ContentParserService(MarkupParserFactory markupParserFactory, FrontMatterParser frontMatterParser) {
        this.markupParserFactory = markupParserFactory;
        this.frontMatterParser = frontMatterParser;
    }

    public List<Content> parseAll(List<SourceFile> sources) {

        return sources.stream()
                .map(this::parse)
                .collect(Collectors.toList());
    }

    public Content parse(SourceFile source) {

        // 1. Extracting front matter
        FrontMatterResult fmResult = frontMatterParser.parse(source.getRawContent());
        ContentMetadata metadata = fmResult.getMetadata();

        MarkupFormat format = detectFormat(source.getExtension());

        MarkupParser parser = markupParserFactory.getParser(format);

        String htmlContent = parser.parse(fmResult.getContent());

        Content content = createContent(source, metadata, htmlContent);

        return content;
    }

    private MarkupFormat detectFormat(String extension) {
        return MarkupFormat.fromExtension(extension);
    }

    private Content createContent(SourceFile source, ContentMetadata metadata, String html) {

        if (source.isPost()) {
            Post post = new Post();

            post.setPublishDate(extractDateFromFilename(source.getFilename()));

            UUID uuid = UUID.nameUUIDFromBytes(source.getFilename().getBytes(StandardCharsets.UTF_8));
            post.setId(uuid.toString());

            post.setHtmlContent(html);

            post.setMetadata(metadata);

            // TODO: fill post other fields

            return post;
        }
        else {
            Page page = new Page();

            UUID uuid = UUID.nameUUIDFromBytes(source.getFilename().getBytes(StandardCharsets.UTF_8));
            page.setId(uuid.toString());

            page.setHtmlContent(html);

            page.setMetadata(metadata);

            // TODO: fill other page fields

            return page;
        }
    }
}
