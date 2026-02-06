package dev.alkv.service.parser;

import dev.alkv.core.domain.ContentMetadata;
import dev.alkv.util.DateUtils;
import org.yaml.snakeyaml.Yaml;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FrontMatterParser {
    private static final String TITLE_FIELD = "title";
    private static final String DATE_FIELD = "date";
    private static final String AUTHOR_FIELD = "author";
    private static final String TAGS_FIELD = "tags";
    private static final String LAYOUT_FIELD = "layout";
    private static final String PUBLISHED_FIELD = "published";

    private static final Pattern FRONT_MATTER_PATTERN =
            Pattern.compile("^---\\s*\\n(.*?)\\n---\\s*\\n(.*)$", Pattern.DOTALL);

    private final Yaml yaml;

    public FrontMatterParser() {
        this.yaml = new Yaml();
    }

    public FrontMatterResult parse(String content) {

        Matcher matcher = FRONT_MATTER_PATTERN.matcher(content);

        if (matcher.find()) {
            String yamlString = matcher.group(1);
            String bodyContent = matcher.group(2);

            Map<String, Object> yamlData = yaml.load(yamlString);

            ContentMetadata metadata = mapToMetadata(yamlData);

            return new FrontMatterResult(metadata, bodyContent);
        }

        return new FrontMatterResult(new ContentMetadata(), content);
    }

    private ContentMetadata mapToMetadata(Map<String, Object> yamlData) {

        ContentMetadata metadata = new ContentMetadata();

        if (yamlData.containsKey(TITLE_FIELD)) {
            metadata.setTitle((String) yamlData.get(TITLE_FIELD));
        }

        if (yamlData.containsKey(DATE_FIELD)) {
            metadata.setDate(DateUtils.parseDate((String) yamlData.get(DATE_FIELD)));
        }

        if (yamlData.containsKey(AUTHOR_FIELD)) {
            metadata.setAuthor((String) yamlData.get(AUTHOR_FIELD));
        }

        if (yamlData.containsKey(TAGS_FIELD)) {
            metadata.setTags((List<String>) yamlData.get(TAGS_FIELD));
        }

        if (yamlData.containsKey(LAYOUT_FIELD)) {
            metadata.setLayout((String) yamlData.get(LAYOUT_FIELD));
        }

        if (yamlData.containsKey(PUBLISHED_FIELD)) {
            metadata.setPublished((Boolean) yamlData.get(PUBLISHED_FIELD));
        }

        // All others fields goes to custom
        Map<String, Object> customFields = new HashMap<>(yamlData);

        customFields.keySet().removeAll(Arrays.asList(
                TITLE_FIELD, DATE_FIELD, AUTHOR_FIELD, TAGS_FIELD, LAYOUT_FIELD, PUBLISHED_FIELD));

        metadata.setCustomFields(customFields);

        return metadata;
    }

    public static class FrontMatterResult {
        private final ContentMetadata metadata;
        private final String content;

        public FrontMatterResult(ContentMetadata metadata, String content) {
            this.metadata = metadata;
            this.content = content;
        }

        public ContentMetadata getMetadata() {
            return metadata;
        }

        public String getContent() {
            return content;
        }
    }
}
