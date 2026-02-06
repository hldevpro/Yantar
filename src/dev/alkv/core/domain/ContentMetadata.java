package dev.alkv.core.domain;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class ContentMetadata {
    private LocalDateTime date;
    private String title;
    private String author;
    private List<String> tags;
    private List<String> categories;
    private String layout;
    private boolean published;
    private Map<String, Object> customFields;

    public ContentMetadata() {
        this.date = LocalDateTime.now();
        title = "";
        this.author = "";
        this.tags = List.of();
        this.categories = List.of();
        this.layout = "";
        this.published = false;
        this.customFields = Map.of();
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public List<String> getTags() {
        return tags;
    }

    public List<String> getCategories() {
        return categories;
    }

    public String getLayout() {
        return layout;
    }

    public boolean isPublished() {
        return published;
    }

    public Map<String, Object> getCustomFields() {
        return customFields;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String setTitle(String title) {
        return this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public void setCategories(List<String> categories) {
        this.categories = categories;
    }

    public void setLayout(String layout) {
        this.layout = layout;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    public void setCustomFields(Map<String, Object> customFields) {
        this.customFields = customFields;
    }
}