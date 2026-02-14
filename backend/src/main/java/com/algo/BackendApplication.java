package com.algo;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/// # BackendApplication
///
/// Point d'entrée principal de l'application backend.
@SpringBootApplication
public class BackendApplication {
    public void main() {
        SpringApplication.run(BackendApplication.class, new String[]{});
    }

    public static void main(String[] args) {
        var app = new BackendApplication();
        app.main();
    }
}
