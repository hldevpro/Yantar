package dev.alkv.cli;

import org.springframework.stereotype.Service;
import javax.inject.Inject;

@Service
public class CommandExecutor {
    private final InitCommand initCommand;

    @Inject
    public CommandExecutor(InitCommand initCommand) {
        this.initCommand = initCommand;
    }

    public void execute(CommandLineArgs args) {

        if (args.isHelp()) {
            printHelp();

            return;
        }

        if (args.isInit()) {
            initCommand.execute();
            return;
        }
    }

    private void printHelp() {
        System.out.println("Yantar Static Site Generator");
        System.out.println("\nUsage: yantar [options]");
        System.out.println("\nOptions:");
        System.out.println("  -init         Initialize new site structure");
        System.out.println("  -make         Make the site");
        System.out.println("  -serve        Start development server");
        System.out.println("  -port <port>  Set server port (default: 4000)");
        System.out.println("  -watch        Watch for changes and rebuild");
        System.out.println("  -clean        Clean build directory");
        System.out.println("  -help, -h     Show this help message");
    }
}
