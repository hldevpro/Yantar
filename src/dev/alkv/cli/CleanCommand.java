package dev.alkv.cli;

import dev.alkv.core.domain.SiteConfig;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;

// TODO: Refactor
@Service
public class CleanCommand {
    private final SiteConfig config;

    @Inject
    public CleanCommand(SiteConfig config) {
        this.config = config;
    }

    public void execute() {
        System.out.println("Cleaning build directory...");

        Path buildDir = Paths.get(config.getBuildConfig().getOutputDir());

        try {
            if (Files.exists(buildDir)) {
                Files.walk(buildDir)
                        .sorted(Comparator.reverseOrder())
                        .forEach(path -> {
                            try {
                                Files.delete(path);
                            }
                            catch (IOException e) {
                                // Ignore
                            }
                        });
                System.out.println("Build directory cleaned.");
            } else {
                System.out.println("Build directory doesn't exist.");
            }
        } catch (IOException e) {
            System.err.println("Failed to clean: " + e.getMessage());
        }
    }
}
