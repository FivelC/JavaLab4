package org.example.lab4.model;

import org.example.lab4.model.Command;

public class MvCommand implements Command {
    @Override
    public void execute(IProcessor processor, String... args) {
        processor.setRegisterValue(args[0], processor.getRegisterValue(args[1]));
    }
}
