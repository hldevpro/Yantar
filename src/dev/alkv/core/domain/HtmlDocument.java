package dev.alkv.core.domain;

public class HtmlDocument {
    private HtmlHead head;
    private HtmlBody body;
    private String doctype;
    private String lang;

    public HtmlDocument(HtmlHead head, HtmlBody body, String doctype, String lang) {
        this.head = head;
        this.body = body;
        this.doctype = doctype;
        this.lang = lang;
    }

    public HtmlHead getHead() {
        return head;
    }

    public HtmlBody getBody() {
        return body;
    }

    public String getDoctype() {
        return doctype;
    }

    public String getLang() {
        return lang;
    }
}
