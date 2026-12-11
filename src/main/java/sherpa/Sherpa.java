package sherpa;

import picocli.CommandLine.Command;
import picocli.CommandLine;

@Command(name = "sherpa", mixinStandardHelpOptions = true, subcommands = { HashCommand.class, PushCommand.class})
public class Sherpa implements Runnable{
    @Override
    public void run() {
        new CommandLine(this).usage(System.out);
    }

}
