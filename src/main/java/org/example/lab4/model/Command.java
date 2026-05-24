package org.example.lab4.model;

public interface Command {
    void execute(IProcessor processor, String... args);
}
