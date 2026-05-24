package org.example.lab4.model;

import java.util.ArrayList;
import java.util.List;

public class ToolsBarModel {
    private static ToolsBarModel instance = new ToolsBarModel();

    private ToolsBarModel(){

    }

    public static ToolsBarModel getInstance() {
        return instance;
    }

    List<IObserver> observerList = new ArrayList<>();

    void event() {
        observerList.forEach(action -> action.event());
    }

    public void addListener(IObserver o) {
        observerList.add(o);
        event();
    }

    public void update() {
        event();
    }
}
