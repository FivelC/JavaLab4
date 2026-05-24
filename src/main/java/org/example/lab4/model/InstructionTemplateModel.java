package org.example.lab4.model;

import java.util.ArrayList;
import java.util.List;

public class InstructionTemplateModel {
    private static InstructionTemplateModel instance = new InstructionTemplateModel();

    private InstructionTemplateModel(){

    }

    public static InstructionTemplateModel getInstance() {
        return instance;
    }

    private static Program program = Main.getProgram();
    List<IObserver> observerList = new ArrayList<>();

    void event() {
        observerList.forEach(action -> action.event());
    }

    public void addListener(IObserver o) {
        observerList.add(o);
        event();
    }

    public void addCommandLine(CommandLine commandLine) {
        program.addCommandLine(commandLine);
        event();
        program.printCommandLines();
    }


    public void removeCommandLine(int index) {
        program.getCommandLines().remove(index);
        event();
        program.printCommandLines();
    }

    public void moveUpCommandLine(int index) {
        CommandLine tmpCommandLine = program.getCommandLines().get(index);
        program.getCommandLines().remove(index);
        program.getCommandLines().add(index-1, tmpCommandLine);
        event();
        program.printCommandLines();
    }

    public void moveDownCommandLine(int index) {
        CommandLine tmpCommandLine = program.getCommandLines().get(index);
        program.getCommandLines().remove(index);
        program.getCommandLines().add(index+1, tmpCommandLine);
        event();
        program.printCommandLines();
    }

    public List<CommandLine> getCommandLines() {
        return program.getCommandLines();
    }
}
