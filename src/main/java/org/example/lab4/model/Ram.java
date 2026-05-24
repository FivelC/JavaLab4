package org.example.lab4.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Ram {
    List<Integer> memory = new ArrayList<>();

    public Ram(int size) {
        for (int i = 0; i < size; i++){
            memory.add(null);
        }
    }


    public int getValue(int address){
        if (memory.get(address - 1) == null){
            return 0;
        }
        return memory.get(address - 1);
    }

    public void setValue(int address, int value){
        memory.set(address - 1, value);
    }

    public int getRealSize(){
        AtomicInteger counter = new AtomicInteger(0);
        memory.forEach(i ->{
            if (i != null) {
                counter.incrementAndGet();
            }
        });
        return counter.get();
    }

    public void reset() {
        memory.replaceAll(ignored -> null);
    }

    public int getGlobalSize() {
        return memory.size();
    }
}
