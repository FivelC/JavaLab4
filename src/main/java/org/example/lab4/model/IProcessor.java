package org.example.lab4.model;

import java.util.List;

public interface IProcessor {
    void exec(List<CommandLine> commands);

    int execNext(CommandLine command, int next);

    void setNextIndex(int value);

    int getRegisterValue(String register);

    void setRegisterValue(String register, int value);

    int getRamValue(int cell);

    void setRamValue(int cell, int value);

    void reset();

    List<Integer> getRegistersValues();
}
