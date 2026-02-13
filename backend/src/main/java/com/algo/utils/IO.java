package com.algo.utils;


import java.util.ArrayList;
import java.util.List;

public class IO {
    private static final ThreadLocal<List<String>> logBuffer = ThreadLocal.withInitial(ArrayList::new);
    private static boolean capturing = false;

    public static void startCapturing() {
        logBuffer.get().clear();
        capturing = true;
    }

    public static List<String> stopCapturing() {
        capturing = false;
        return new ArrayList<>(logBuffer.get());
    }

    public static void println() {
        System.out.println();
        if (capturing) {
            logBuffer.get().add("");
        }
    }

    public static void println(Object x) {
        String s = String.valueOf(x);
        System.out.println(s);
        if (capturing) {
            logBuffer.get().add(s);
        }
    }

    public static void print(Object x) {
        String s = String.valueOf(x);
        System.out.print(s);
        if (capturing) {
            // For simplicity, we add to the list. 
            // In a real scenario, we might want to handle partial lines.
            logBuffer.get().add(s);
        }
    }

    public static void printf(String format, Object... args) {
        String s = String.format(format, args);
        System.out.print(s);
        if (capturing) {
            logBuffer.get().add(s);
        }
    }
}
