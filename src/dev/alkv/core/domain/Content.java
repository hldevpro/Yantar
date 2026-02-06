package dev.alkv.core.domain;

import dev.alkv.core.enums.ContentType;

import java.util.Locale;

// Abstract content model (base class for all content)
public abstract class Content {
    private String id = "";
    private String title = "";
    private String slug ="";
    private ContentMetadata metadata = new ContentMetadata();
    private String rawContent = "";
    private String htmlContent ="";
    private ContentType type = ContentType.UNDEFINED;
    private Locale locale = Locale.getDefault();

    public Content() {
    }

    public Content(String id, String title, String slug, ContentMetadata metadata, String rawContent, String htmlContent, ContentType type, Locale locale) {
        this.id = id;
        this.title = title;
        this.slug = slug;
        this.metadata = metadata;
        this.rawContent = rawContent;
        this.htmlContent = htmlContent;
        this.type = type;
        this.locale = locale;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSlug() {
        return slug;
    }

    public ContentMetadata getMetadata() {
        return metadata;
    }

    public String getRawContent() {
        return rawContent;
    }

    public String getHtmlContent() {
        return htmlContent;
    }

    public ContentType getType() {
        return type;
    }

    public Locale getLocale() {
        return locale;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public void setMetadata(ContentMetadata metadata) {
        this.metadata = metadata;
    }

    public void setRawContent(String rawContent) {
        this.rawContent = rawContent;
    }

    public void setHtmlContent(String htmlContent) {
        this.htmlContent = htmlContent;
    }

    public void setType(ContentType type) {
        this.type = type;
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
    }
}