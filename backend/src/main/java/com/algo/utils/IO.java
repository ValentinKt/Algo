package com.algo.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/// # IO
///
/// Classe utilitaire pour la gestion des entrées/sorties et la capture des logs d'exécution.
public class IO {
    private static final ThreadLocal<List<String>> logBuffer = ThreadLocal.withInitial(ArrayList::new);
    private static final ThreadLocal<Consumer<String>> logListener = new ThreadLocal<>();
    private static final ThreadLocal<Boolean> capturing = ThreadLocal.withInitial(() -> false);

    /// Active la capture des sorties console.
    public static void startCapturing() {
        logBuffer.get().clear();
        capturing.set(true);
        logListener.remove();
    }

    /// Active la capture des sorties console avec un écouteur de ligne.
    ///
    /// @param listener le callback déclenché à chaque println.
    public static void startCapturing(Consumer<String> listener) {
        startCapturing();
        logListener.set(listener);
    }

    /// Désactive la capture et retourne les logs accumulés.
    ///
    /// @return la liste des messages capturés.
    public static List<String> stopCapturing() {
        capturing.set(false);
        logListener.remove();
        return new ArrayList<>(logBuffer.get());
    }

    /// Affiche un message sur la console et le capture si la capture est active.
    ///
    /// @param message le message à afficher.
    public static void println(String message) {
        if (capturing.get()) {
            logBuffer.get().add(message);
            var listener = logListener.get();
            if (listener != null) {
                listener.accept(message);
            }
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
        if (capturing.get()) {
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
