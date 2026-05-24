package org.example.lab4.model;

import org.example.lab4.model.CommandLine;
import org.example.lab4.model.IProcessor;
import org.example.lab4.model.Program;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;

public class Executor {
    IProcessor processor;
    int next = 0;

    public Executor(IProcessor processor) {
        this.processor = processor;
    }

    public void run(Program program){
        List<CommandLine> commandLines = new ArrayList<>();
        for (CommandLine c : program){
            commandLines.add(c);
        }
        processor.exec(commandLines);
    }

    public void runNext(Program program) {
        if (next == program.getCommandLines().size()){
            return;
        }
        next = processor.execNext(program.getCommandLines().get(next), next);
    }

    public void reset() {
        next = 0;
    }

    public int getNext() {
        return next;
    }
}
