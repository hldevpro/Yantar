package dev.alkv.component.html;

public class Script extends HtmlElement {
    public Script(String src) {
        super("script");

        if (src != null) {
            attr("src", src);
        }
    }
}
