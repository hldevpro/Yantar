package dev.alkv.core.domain;

import dev.alkv.core.enums.ContentType;

import java.time.LocalDate;
import java.util.Locale;

public class Post extends Content {

    private LocalDate publishDate;
    private String excerpt;

    public Post() {
        super();
    }

    public String getPermalink() {
        // TODO: Генерация по паттерну: /yyyy/MM/dd/slug

        return publishDate.toString();
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDate publishDate) {
        this.publishDate = publishDate;
    }

    public String getExcerpt() {
        return excerpt;
    }

    public void setExcerpt(String excerpt) {
        this.excerpt = excerpt;
    }
}
