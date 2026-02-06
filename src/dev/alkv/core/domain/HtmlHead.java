package dev.alkv.core.domain;

import dev.alkv.component.html.Link;
import dev.alkv.component.html.Meta;
import dev.alkv.component.html.Script;

import java.util.List;

public class HtmlHead {
    private String title;
    private List<Meta> metas;
    private List<Link> links;
    private List<Script> scripts;

    public HtmlHead(String title, List<Meta> metas, List<Link> links, List<Script> scripts) {
        this.title = title;
        this.metas = metas;
        this.links = links;
        this.scripts = scripts;
    }

    public String getTitle() {
        return title;
    }

    public List<Meta> getMetas() {
        return metas;
    }

    public List<Link> getLinks() {
        return links;
    }

    public List<Script> getScripts() {
        return scripts;
    }
}
