package dev.alkv.component.html;

public class Link extends HtmlElement {

    public Link(String href) {
        super("a");

        attr("href", href);
    }
}
