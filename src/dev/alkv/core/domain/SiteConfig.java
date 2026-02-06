package dev.alkv.core.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Site configuration
public class SiteConfig {
    private String title;
    private String description;
    private String baseUrl;
    private String defaultLocale;
    private List<String> supportedLocales;
    private Map<String, String> permalinkPatterns;
    private BuildConfig buildConfig;


    public SiteConfig(String title, String description, String baseUrl, String defaultLocale) {
        this(title, description, baseUrl, defaultLocale, List.of(defaultLocale), null, null);
    }

    public SiteConfig(String title, String description, String baseUrl, String defaultLocale, List<String> supportedLocales, Map<String, String> permalinkPatterns, BuildConfig buildConfig) {
        this.title = title;
        this.description = description;
        this.baseUrl = baseUrl;
        this.defaultLocale = defaultLocale;
        this.supportedLocales = supportedLocales;
        this.permalinkPatterns = permalinkPatterns != null ? permalinkPatterns: new HashMap<>();
        this.buildConfig = buildConfig != null ? buildConfig : new BuildConfig();
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public String getDefaultLocale() {
        return defaultLocale;
    }

    public List<String> getSupportedLocales() {
        return supportedLocales;
    }

    public Map<String, String> getPermalinkPatterns() {
        return permalinkPatterns;
    }

    public BuildConfig getBuildConfig() {
        return buildConfig;
    }

    public void setSupportedLocales(List<String> supportedLocales) {
        this.supportedLocales = supportedLocales;
    }

    public void setPermalinkPatterns(Map<String, String> permalinkPatterns) {
        this.permalinkPatterns = permalinkPatterns;
    }

    public void setBuildConfig(BuildConfig buildConfig) {
        this.buildConfig = buildConfig;
    }
}