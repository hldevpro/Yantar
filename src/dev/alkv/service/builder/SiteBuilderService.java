package dev.alkv.service.builder;

import dev.alkv.core.domain.Content;
import dev.alkv.core.domain.SiteConfig;
import dev.alkv.core.enums.BuildPhase;
import dev.alkv.infrastructure.scanner.ScannerService;
import dev.alkv.infrastructure.scanner.SourceFile;
import dev.alkv.service.ConfigurationService;
import dev.alkv.service.parser.ContentParserService;
import dev.alkv.util.exceptions.BuildException;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;

@Service
public class SiteBuilderService {
    private final ConfigurationService configService;
    private final ScannerService scannerService;
    private final ContentParserService parserService;

    @Inject
    public SiteBuilderService(ConfigurationService configService,
                              ScannerService scannerService,
                              ContentParserService parserService) {
        this.configService = configService;
        this.parserService = parserService;
        this.scannerService = scannerService;
    }

    public BuildResult buildSite() throws BuildException {
        BuildContext context = new BuildContext();

        SiteConfig config = configService.loadConfiguration();
        context.setConfig(config);

        List<SourceFile> sources = scannerService.scanAllContent();
        context.setSourceFiles(sources);

        List<Content> contents = parserService.parseAll(sources);
        context.setContents(contents);


        // TODO: Process (syntax highlite, link processing)
        // List<Content> processed = processorService.processAll(contents);

        // TODO: Render HTML
        // List<RenderedContent> rendered = renderingService.renderAll(processed);

        // TODO: Write files
        // writerService.writeAll(rendered, config.getBuildConfig().getOutputDir());

        // TODO: Generate sitemap
//        if (config.getBuildConfig().isGenerateSitemap()) {
//            sitemapGenerator.generateSitemap(contents, config);
//        }

        return context.toBuildResult();
    }

    public void cleanBuild() {
        // TODO: Need build folder cleanup implementation
    }

    public static class BuildContext {
        private SiteConfig config;
        private List<SourceFile> sourceFiles;
        private List<Content> contents;
        private Map<BuildPhase, Long> timings;
        private List<BuildError> errors;

        public SiteConfig getConfig() {
            return config;
        }

        public void setConfig(SiteConfig config) {
            this.config = config;
        }

        public List<SourceFile> getSourceFiles() {
            return sourceFiles;
        }

        public void setSourceFiles(List<SourceFile> sourceFiles) {
            this.sourceFiles = sourceFiles;
        }

        public List<Content> getContents() {
            return contents;
        }

        public void setContents(List<Content> contents) {
            this.contents = contents;
        }

        public Map<BuildPhase, Long> getTimings() {
            return timings;
        }

        public void setTimings(Map<BuildPhase, Long> timings) {
            this.timings = timings;
        }

        public List<BuildError> getErrors() {
            return errors;
        }

        public void setErrors(List<BuildError> errors) {
            this.errors = errors;
        }

        public BuildResult toBuildResult() {
            BuildResult result =  new BuildResult();

            result.setSuccess(errors.isEmpty());

            result.setTotalTime(timings.entrySet().stream().mapToLong(Map.Entry::getValue).sum());

            result.setErrors(errors);

            // TODO: fill other fields

            return result;
        }
    }

    public static class BuildResult {
        private boolean success;
        private int pagesGenerated;
        private int postsGenerated;
        private long totalTime;
        private List<BuildError> errors;

        public boolean isSuccess() {
            return success;
        }

        public void setSuccess(boolean success) {
            this.success = success;
        }

        public int getPagesGenerated() {
            return pagesGenerated;
        }

        public void setPagesGenerated(int pagesGenerated) {
            this.pagesGenerated = pagesGenerated;
        }

        public int getPostsGenerated() {
            return postsGenerated;
        }

        public void setPostsGenerated(int postsGenerated) {
            this.postsGenerated = postsGenerated;
        }

        public long getTotalTime() {
            return totalTime;
        }

        public void setTotalTime(long totalTime) {
            this.totalTime = totalTime;
        }

        public List<BuildError> getErrors() {
            return errors;
        }

        public void setErrors(List<BuildError> errors) {
            this.errors = errors;
        }
    }

    public static class BuildError {
        private String filename;
        private String description;

        public String getFilename() {
            return filename;
        }

        public void setFilename(String filename) {
            this.filename = filename;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }
}
