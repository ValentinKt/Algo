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

    public static void println(String message) {
        if (capturing) {
            logBuffer.get().add(message);
        }
        System.out.println(message);
    }

    public static void println() {
        println("");
    }

    public static void print(String message) {
        if (capturing) {
            List<String> buffer = logBuffer.get();
            if (buffer.isEmpty()) {
                buffer.add(message);
            } else {
                int lastIdx = buffer.size() - 1;
                buffer.set(lastIdx, buffer.get(lastIdx) + message);
            }
        }
        System.out.print(message);
    }
}
