package com.concurrencyvisualizer.agent;

import java.lang.instrument.Instrumentation;

public class VisualizerAgent {
    public static void premain(String agentArgs, Instrumentation inst) {
        System.out.println("Visualizer Agent is running.");
    }
}