package dev.alkv.cli;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;

@Service
public class InitCommand {
    private static final String DEFAULT_INDEX =
            "---\n" +
            "title: Welcome\n" +
            "layout: default\n" +
            "---\n\n" +
            "# Welcome to your site!\n\n" +
            "This site is generated with Yantar (c).";

    private static final String DEFAULT_POST =
            "---\n" +
            "title: First Post\n" +
            "layout: post\n" +
            "author: Admin\n" +
            "tags: [hello, world]\n" +
            "---\n\n" +
            "# Hello World\n\n" +
            "This is your first blog post.";

    private static final String DEFAULT_LAYOUT =
            "<!DOCTYPE html>\n" +
             "<html lang=\"en\">\n" +
             "<head>\n" +
             "    <meta charset=\"UTF-8\">\n" +
             "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
             "    <title>${title}</title>\n" +
             "</head>\n" +
             "<body>\n" +
             "    <header>\n" +
             "        <h1>My Site</h1>\n" +
             "    </header>\n" +
             "    <main>\n" +
             "        ${content}\n" +
             "    </main>\n" +
             "    <footer>\n" +
             "        <p>&copy; 2025</p>\n" +
             "    </footer>\n" +
             "</body>\n" +
             "</html>";

    private static final String DEFAULT_CONFIG =
            "title: My First Site\n" +
            "description: A static site generated with Yantar (c)\n" +
            "baseUrl: http://localhost:4000\n" +
            "defaultLocale: en\n\n" +
            "buildConfig:\n" +
            "  sourceDir: .\n" +
            "  outputDir: build\n" +
            "  postsDir: posts\n" +
            "  layoutsDir: layouts\n" +
            "  assetsDir: assets\n" +
            "  highlightCode: true\n" +
            "  generateSitemap: true\n";

    public void execute() {
        try {
            Files.createDirectories(Paths.get("posts"));
            Files.createDirectories(Paths.get("layouts"));
            Files.createDirectories(Paths.get("assets/css"));
            Files.createDirectories(Paths.get("assets/js"));
            Files.createDirectories(Paths.get("assets/images"));

            Files.writeString(Paths.get("index.md"), DEFAULT_INDEX);

            LocalDate today = LocalDate.now();

            String postFilename = String.format("posts/%04d-%02d-%02d-first-post.md",
                    today.getYear(), today.getMonthValue(), today.getDayOfMonth());

            Files.writeString(Paths.get(postFilename), DEFAULT_POST);

            Files.writeString(Paths.get("layouts/default.ftl"), DEFAULT_LAYOUT);
            Files.writeString(Paths.get("_config.yml"), DEFAULT_CONFIG);

            System.out.println("Site initialized successfully!");
            System.out.println("Run 'yantar -make -serve' to make and preview your site.");
        }
        catch (IOException e) {
            System.err.println("Failed to initialize site: " + e.getMessage());
            System.exit(1);
        }
    }
}
