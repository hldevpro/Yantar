package dev.alkv.core.domain;

import dev.alkv.core.enums.ContentType;

import java.util.Locale;

// Site page
public class Page extends Content {
    private String permalink;
    private Integer order;

    public Page() {
        super();
    }

    public String getPermalink() {
        return permalink;
    }

    public Integer getOrder() {
        return order;
    }

    public void setPermalink(String permalink) {
        this.permalink = permalink;
    }

    public void setOrder(Integer order) {
        this.order = order;
    }
}