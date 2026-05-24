package org.example.lab4.model;

public class LdCommand implements Command {
    @Override
    public void execute(IProcessor processor, String... args) {
        processor.setRegisterValue(args[0], processor.getRamValue(Integer.parseInt(args[1])));
    }
}
