package dev.alkv.cli;

import org.kohsuke.args4j.Option;

public class CommandLineArgs {
    @Option(name = "-init", usage = "Initialize new site structure")
    private boolean init;

    @Option(name = "-make", usage = "Make the site")
    private boolean make;

    @Option(name = "-serve", usage = "Start development http server")
    private boolean serve;

    @Option(name = "-port", usage = "Server port (default: 4000)")
    private int port = 4000;

    @Option(name = "-watch", usage = "Watch for changes and rebuild")
    private boolean watch;

    @Option(name = "-clean", usage = "Clean build directory")
    private boolean clean;

    @Option(name = "-help", usage = "Show help", aliases = {"-h"})
    private boolean help;

    public boolean isInit() {
        return init;
    }

    public boolean isMake() {
        return make;
    }

    public boolean isServe() {
        return serve;
    }

    public int getPort() {
        return port;
    }

    public boolean isWatch() {
        return watch;
    }

    public boolean isClean() {
        return clean;
    }

    public boolean isHelp() {
        return help;
    }
}
