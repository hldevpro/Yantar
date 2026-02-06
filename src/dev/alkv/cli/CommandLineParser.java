package dev.alkv.cli;

import org.kohsuke.args4j.CmdLineException;
import org.springframework.stereotype.Service;

import org.kohsuke.args4j.CmdLineParser;

@Service
public class CommandLineParser {
    public CommandLineArgs parse(String[] args) {
        CommandLineArgs parsedArgs = new CommandLineArgs();
        CmdLineParser parser = new CmdLineParser(parsedArgs);

        try {
            parser.parseArgument(args);
        }
        catch (CmdLineException e) {
            System.err.println(e.getMessage());

            parser.printUsage(System.err);

            System.exit(1);

            return null;
        }

        return parsedArgs;
    }
}
