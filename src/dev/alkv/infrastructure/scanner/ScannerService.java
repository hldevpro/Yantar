package dev.alkv.infrastructure.scanner;

import dev.alkv.core.domain.SiteConfig;
import dev.alkv.util.exceptions.ScanException;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ScannerService {
    private static final Set<String> SUPPORTED_MARKUP_EXTENSIONS = Set.of("md", "mkd", "markdown", "textile");

    private final SiteConfig config;

    @Inject
    public ScannerService(SiteConfig config) {
        this.config = config;
    }

    public List<SourceFile> scanAllContent() {
        List<SourceFile> sources = new ArrayList<>();

        sources.addAll(scanPosts());

        sources.addAll(scanPages());

        return sources;
    }

    public List<SourceFile> scanPosts() {
        Path postsDir = Paths.get(config.getBuildConfig().getPostsDir());

        try {
            return Files.walk(postsDir)
                    .filter(Files::isRegularFile)
                    .filter(Files::isReadable)
                    .filter(this::isMarkupFile)
                    .filter(this::isPostFile)
                    .map(path -> createSourceFile(path, true))
                    .collect(Collectors.toList());
        }
        catch (IOException ex) {
            throw new ScanException("Failed to scan posts", ex);
        }
    }

    public List<SourceFile> scanPages() {
        Path sourceDir = Paths.get(config.getBuildConfig().getSourceDir());

        try {
            return Files.walk(sourceDir)
                    .filter(Files::isRegularFile)
                    .filter(Files::isReadable)
                    .filter(this::isMarkupFile)
                    .map(path -> createSourceFile(path, false))
                    .collect(Collectors.toList());
        }
        catch (IOException ex) {
            throw new ScanException("Failed to scan pages", ex);
        }
    }

    private String getExtension(Path path) {

        String filename = path.getFileName().toString();

        int lastDot = filename.lastIndexOf('.');

        return lastDot > 0 ? filename.substring(lastDot + 1) : "";
    }

    private boolean isMarkupFile(Path path) {
        String fileExtension = getExtension(path);

        return SUPPORTED_MARKUP_EXTENSIONS.contains(fileExtension);
    }

    private boolean isPostFile(Path path) {
        String filename = path.getFileName().toString();

        // Only files with name like: yyyy-MM-dd-postname.ext
        return filename.matches("\\d{4}-\\d{2}-\\d{2}-.+\\..+");
    }

    private SourceFile createSourceFile(Path path, boolean isPost) {
        try {
            String content = Files.readString(path);

            SourceFile sourceFile = new SourceFile(
                    path,
                    path.getFileName().toString(),
                    getExtension(path),
                    content,
                    isPost,
                    Files.getLastModifiedTime(path).toInstant());

            return sourceFile;

        } catch (IOException e) {
            throw new ScanException("Failed to read file: " + path, e);
        }
    }
}
