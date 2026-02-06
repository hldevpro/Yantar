package dev.alkv.core.domain;

import java.util.List;
import java.util.Locale;
import java.util.Map;

// General site model
public class Site {
    private SiteConfig config;
    private List<Page> pages;
    private List<Post> posts;
    private Map<String, Locale> locales;
    private Map<String, Object> metadata;


}