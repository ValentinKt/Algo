package com.algo.utils;

import java.util.ArrayList;
import java.util.List;

/// # IO
///
/// Classe utilitaire pour la gestion des entrées/sorties et la capture des logs d'exécution.
public class IO {
    private static final ThreadLocal<List<String>> logBuffer = ThreadLocal.withInitial(ArrayList::new);
    private static boolean capturing = false;

    /// Active la capture des sorties console.
    public static void startCapturing() {
        logBuffer.get().clear();
        capturing = true;
    }

    /// Désactive la capture et retourne les logs accumulés.
    ///
    /// @return la liste des messages capturés.
    public static List<String> stopCapturing() {
        capturing = false;
        return new ArrayList<>(logBuffer.get());
    }

    /// Affiche un message sur la console et le capture si la capture est active.
    ///
    /// @param message le message à afficher.
    public static void println(String message) {
        if (capturing) {
            logBuffer.get().add(message);
        }
        System.out.println(message);
    }

    /// Affiche une ligne vide.
    public static void println() {
        println("");
    }

    /// Affiche un message sans retour à la ligne et le capture si la capture est active.
    ///
    /// @param message le message à afficher.
    public static void print(String message) {
        if (capturing) {
            var buffer = logBuffer.get();
            if (buffer.isEmpty()) {
                buffer.add(message);
            } else {
                var lastIdx = buffer.size() - 1;
                buffer.set(lastIdx, buffer.get(lastIdx) + message);
            }
        }
        System.out.print(message);
    }
}
