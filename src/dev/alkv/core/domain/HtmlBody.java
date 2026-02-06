package dev.alkv.core.domain;

import dev.alkv.component.html.HtmlElement;

import java.util.List;
import java.util.Map;

public class HtmlBody {
    private List<HtmlElement> elements;
    private Map<String, String> attributes;

    public HtmlBody(List<HtmlElement> elements) {
        this.elements = elements;
    }

    public List<HtmlElement> getElements() {
        return elements;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }
}
