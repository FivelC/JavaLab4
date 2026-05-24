package org.example.lab4.model;

import org.example.lab4.model.Instruction;

import java.util.Arrays;

public class CommandLine {
    Instruction instruction;
    String[] args;

    public CommandLine(String instruction, String... args) {
        this.instruction = Instruction.valueOf((instruction.toUpperCase()));
        this.args = args;
    }

    public Instruction getInstruction() {
        return instruction;
    }

    public String[] getArgs() {
        return args;
    }

    @Override
    public String toString() {
        return String.valueOf(instruction).toLowerCase()+ " " + Arrays.toString(args);
    }
}
