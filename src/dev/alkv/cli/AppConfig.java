package dev.alkv.cli;

import dev.alkv.core.domain.SiteConfig;
import dev.alkv.service.ConfigurationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "dev.alkv")
public class AppConfig {
    @Bean
    public SiteConfig siteConfig() {
        ConfigurationService configService = new ConfigurationService();

        return configService.loadConfiguration();
    }
}
