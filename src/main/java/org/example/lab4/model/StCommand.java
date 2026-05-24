package org.example.lab4.model;

import org.example.lab4.model.Command;

public class StCommand implements Command {

    @Override
    public void execute(IProcessor processor, String... args) {
        processor.setRamValue(Integer.parseInt(args[1]), processor.getRegisterValue(args[0]));
    }
}
