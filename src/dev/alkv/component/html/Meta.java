package dev.alkv.component.html;

public class Meta extends HtmlElement {

    public Meta(String name, String content) {
        super("meta");
        attr("name", name);
        attr("content", content);
    }

    @Override
    protected boolean isSelfClosing() {
        return true;
    }
}
