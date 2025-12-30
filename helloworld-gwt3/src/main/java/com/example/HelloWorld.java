package com.example;

import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.RootPanel;

public class HelloWorld implements EntryPoint {
    public void onModuleLoad() {
        RootPanel.get().add(new Label("Hello, World from GWT!"));
        RootPanel.get().add(new Label("Super Dev Mode ✅ WORKING!"));
    }
}