package edu.hse.bankapp.decorator;

import edu.hse.bankapp.command.Command;

public class TimedCommandDecorator implements Command {
    private final Command command;
    private long durationMs;

    public TimedCommandDecorator(Command command) {
        this.command = command;
    }

    @Override
    public void execute() {
        long start = System.nanoTime();
        command.execute();
        durationMs = (System.nanoTime() - start) / 1_000_000;
    }

    public long getDurationMs() {
        return durationMs;
    }
}
