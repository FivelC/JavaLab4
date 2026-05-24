package org.example.lab4.model;

import org.example.lab4.model.Command;

public class InitCommand implements Command {
    @Override
    public void execute(IProcessor processor, String... args) {
        processor.setRamValue(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
    }
}
