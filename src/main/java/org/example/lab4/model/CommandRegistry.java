package org.example.lab4.model;

import org.example.lab4.model.LdCommand;

import java.util.HashMap;
import java.util.Map;

public class CommandRegistry {
    private final Map<Instruction, Command> commands = new HashMap<>();

    public CommandRegistry() {
        commands.put(Instruction.LD, new LdCommand());
        commands.put(Instruction.ST, new StCommand());
        commands.put(Instruction.MV, new MvCommand());
        commands.put(Instruction.INIT, new InitCommand());
        commands.put(Instruction.PRINT, new PrintCommand());
        commands.put(Instruction.ADD, new AddCommand());
        commands.put(Instruction.SUB, new SubCommand());
        commands.put(Instruction.MULT, new MultCommand());
        commands.put(Instruction.DIV, new DivCommand());
        commands.put(Instruction.JUMP, new JumpCommand());

    }

    public Command get(Instruction type){
        return commands.get(type);
    }
}
