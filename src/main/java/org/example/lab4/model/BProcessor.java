package org.example.lab4.model;

import org.example.lab4.model.Processor;

public class BProcessor {
    static Processor cpu;

    public static IProcessor build(Ram ram) {
        if (cpu == null) {
            cpu = new Processor(ram);
        }
        return cpu;
    }
}
