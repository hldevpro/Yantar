package dev.alkv;

import dev.alkv.cli.AppConfig;
import dev.alkv.cli.CommandExecutor;
import dev.alkv.cli.CommandLineArgs;
import dev.alkv.cli.CommandLineParser;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class YantarApplicarion {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        CommandLineParser parser = context.getBean(CommandLineParser.class);
        CommandLineArgs parsedArgs = parser.parse(args);

        CommandExecutor executor = context.getBean(CommandExecutor.class);
        executor.execute(parsedArgs);
    }
}
