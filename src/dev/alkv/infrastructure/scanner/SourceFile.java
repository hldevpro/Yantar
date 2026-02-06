package dev.alkv.infrastructure.scanner;

import java.nio.file.Path;
import java.time.Instant;

public class SourceFile {
    private Path path;
    private String filename;
    private String extension;
    private String rawContent;
    private boolean isPost;
    private Instant lastModified;

    public SourceFile(Path path, String filename, String extension, String rawContent, boolean isPost, Instant lastModified) {
        this.path = path;
        this.filename = filename;
        this.extension = extension;
        this.rawContent = rawContent;
        this.isPost = isPost;
        this.lastModified = lastModified;
    }

    public Path getPath() {
        return path;
    }

    public String getFilename() {
        return filename;
    }

    public String getExtension() {
        return extension;
    }

    public String getRawContent() {
        return rawContent;
    }

    public boolean isPost() {
        return isPost;
    }

    public Instant getLastModified() {
        return lastModified;
    }
}
