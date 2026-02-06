package dev.alkv.cli;

import org.springframework.stereotype.Service;

import javax.inject.Inject;

@Service
public class BuildCommand {
    private final SiteBuilderService siteBuilder;
    private final AssetsCopier assetsCopier;

    @Inject
    public BuildCommand(SiteBuilderService siteBuilder, AssetsCopier assetsCopier) {
        this.siteBuilder = siteBuilder;
        this.assetsCopier = assetsCopier;
    }

    public void execute() {
        System.out.println("Building site...");
        long startTime = System.currentTimeMillis();

        try {
            BuildResult result = siteBuilder.buildSite();
            assetsCopier.copyAssets();

            long duration = System.currentTimeMillis() - startTime;

            System.out.println("\nBuild completed successfully!");
            System.out.println("Pages: " + result.getPagesGenerated());
            System.out.println("Posts: " + result.getPostsGenerated());
            System.out.println("Time: " + duration + "ms");

        } catch (Exception e) {
            System.err.println("Build failed: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
