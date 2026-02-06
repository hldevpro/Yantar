package dev.alkv.util;

import dev.alkv.core.domain.BuildConfig;
import dev.alkv.core.domain.SiteConfig;
import dev.alkv.util.exceptions.ValidationException;

public class ConfigValidator {
    public static void validate(SiteConfig config) {

        if (config == null) {
            throw new ValidationException("Site config cannot be null");
        }

        if (StringUtils.isEmpty(config.getTitle())) {
            throw new ValidationException("Site title is required");
        }

        BuildConfig buildConfig = config.getBuildConfig();
        if (buildConfig == null) {
            throw new ValidationException("Build config is required");
        }

        if (StringUtils.isEmpty(buildConfig.getOutputDir())) {
            throw new ValidationException("Output directory is required");
        }
    }
}
