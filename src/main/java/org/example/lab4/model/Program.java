package org.example.lab4.model;

import org.example.lab4.model.CommandLine;
import org.example.lab4.model.Instruction;

import java.util.*;
import java.util.stream.Collectors;

public class Program implements Iterable<CommandLine> {
    List<CommandLine> commandLines = new ArrayList<>();
    List<Integer> memoryUsage = new ArrayList<>();

    public Program() {

    }

    void printCommandLines(){
        System.out.println("---------------------------------------");
        commandLines.forEach(System.out::println);
        System.out.println("---------------------------------------");
    }

    void addCommandLine(CommandLine commandLine){
        commandLines.add(commandLine);
    }

    void removeCommandLine(CommandLine commandLine){
        commandLines.remove(commandLine);
    }

    public List<CommandLine> getCommandLines() {
        return commandLines;
    }

    @Override
    public Iterator<CommandLine> iterator() {
        return this.commandLines.iterator();
    }

    public void add(CommandLine command) {
        commandLines.add(command);
        if (command.getInstruction() == Instruction.INIT){
            memoryUsage.add(Integer.parseInt(command.getArgs()[0]));
        }
    }

    public String mostPopularInstruction() {
        Map<String, Integer> instructionCounter = getInstructionsUsages();
        String mostPopular;
        mostPopular = instructionCounter.entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse(null);
        return mostPopular;
    }

    public String memoryRange() {
        return memoryUsage.stream().min(Integer::compareTo).get() + "-" + memoryUsage.stream().max(Integer::compareTo).get();
    }

    private Map<String, Integer> getInstructionsUsages() {
        Map<String, Integer> instructionCounter = new HashMap<>();
        commandLines.forEach(c -> {
            String instruction = c.getInstruction().toString().toLowerCase();
            if (instructionCounter.containsKey(instruction)) {
                instructionCounter.put(instruction, instructionCounter.get(instruction) + 1);
            } else {
                instructionCounter.put(instruction, 1);
            }
        });
        return instructionCounter;
    }

    public List<String> getInstructionsDecendingOrder() {
        Map<String, Integer> instructionCounter = getInstructionsUsages();
        List<String> sortedKeys = instructionCounter.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        List<String> returnList = new ArrayList<>();
        for (String s : sortedKeys){
            returnList.add(s + ": " + instructionCounter.get(s) + ";");
        }
        return returnList;
    }
}
