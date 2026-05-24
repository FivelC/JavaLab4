package org.example.lab4.model;

import org.example.lab4.model.Command;

public class JumpCommand implements Command {
    @Override
    public void execute(IProcessor processor, String... args) {
        String left, sign, right;
        String[] temp = args[0].split("(?<=(==|<=|>=|>|<))|(?=(==|<=|>=|>|<))");
        left = temp[0];
        sign = temp[1];
        right = temp[2];
        switch (sign) {
            case "<": {
                if (processor.getRegisterValue(left) < processor.getRegisterValue(right)) {
                    processor.setNextIndex(Integer.parseInt(args[1])-1);
                }
                break;
            }
            case ">": {
                if (processor.getRegisterValue(left) > processor.getRegisterValue(right)) {
                    processor.setNextIndex(Integer.parseInt(args[1])-1);
                }
                break;
            }
            case "==": {
                if (processor.getRegisterValue(left) == processor.getRegisterValue(right)) {
                    processor.setNextIndex(Integer.parseInt(args[1])-1);
                }
                break;
            }
            case "<=": {
                if (processor.getRegisterValue(left) <= processor.getRegisterValue(right)) {
                    processor.setNextIndex(Integer.parseInt(args[1])-1);
                }
                break;
            }
            case ">=": {
                if (processor.getRegisterValue(left) >= processor.getRegisterValue(right)) {
                    processor.setNextIndex(Integer.parseInt(args[1])-1);
                }
                break;
            }
            default: {throw new RuntimeException("Unknown condition!");}
        }
    }
}
