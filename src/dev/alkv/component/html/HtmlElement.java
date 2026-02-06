package dev.alkv.component.html;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class HtmlElement {
    protected String tagName;
    protected Map<String, String> attributes;
    protected List<HtmlElement> children;
    protected String textContent;

    public HtmlElement(String tagName) {
        this.tagName = tagName;
        this.attributes = new HashMap<>();
        this.children = new ArrayList<>();
    }

    public HtmlElement attr(String name, String value) {
        attributes.put(name, value);

        return this;
    }

    public HtmlElement addClass(String className) {
        String current = attributes.getOrDefault("class", "");

        attributes.put("class", current.isEmpty() ? className : current + " " + className);

        return this;
    }

    public HtmlElement appendChild(HtmlElement child) {
        children.add(child);

        return this;
    }

    public HtmlElement text(String text) {
        this.textContent = text;

        return this;
    }

    public String toHtml() {
        StringBuilder sb = new StringBuilder();

        sb.append("<").append(tagName);

        for (var attr: attributes.entrySet()) {
            sb.append(" ").append(attr.getKey()).append("=\"").append(escapeHtml(attr.getValue())).append("\"");
        }

        if (isSelfClosing()) {
            sb.append(" />");
        }
        else {
            sb.append(">");

            if (textContent != null) {
                sb.append(escapeHtml(textContent));
            }

            for (HtmlElement child : children) {
                sb.append(child.toHtml());
            }

            sb.append("</").append(tagName).append(">");
        }

        return sb.toString();
    }

    protected boolean isSelfClosing() {
        return false;
    }

    protected String escapeHtml(String text) {

        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }
}
