package dev.alkv.core.domain;

// Build configuration
public class BuildConfig {
    private String sourceDir = "";
    private String outputDir = "";
    private String postsDir = "";
    private String layoutsDir = "";
    private String assetsDir = "";
    private boolean highlightCode;
    private boolean generateSitemap;


    public String getSourceDir() {
        return sourceDir;
    }

    public String getOutputDir() {
        return outputDir;
    }

    public String getPostsDir() {
        return postsDir;
    }

    public String getLayoutsDir() {
        return layoutsDir;
    }

    public String getAssetsDir() {
        return assetsDir;
    }

    public boolean isHighlightCode() {
        return highlightCode;
    }

    public boolean isGenerateSitemap() {
        return generateSitemap;
    }

    public void setSourceDir(String sourceDir) {
        this.sourceDir = sourceDir;
    }

    public void setOutputDir(String outputDir) {
        this.outputDir = outputDir;
    }

    public void setPostsDir(String postsDir) {
        this.postsDir = postsDir;
    }

    public void setLayoutsDir(String layoutsDir) {
        this.layoutsDir = layoutsDir;
    }

    public void setAssetsDir(String assetsDir) {
        this.assetsDir = assetsDir;
    }

    public void setHighlightCode(boolean highlightCode) {
        this.highlightCode = highlightCode;
    }

    public void setGenerateSitemap(boolean generateSitemap) {
        this.generateSitemap = generateSitemap;
    }
}