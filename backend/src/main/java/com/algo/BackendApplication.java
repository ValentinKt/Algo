package com.algo;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {
    public void main() {
        SpringApplication.run(BackendApplication.class, new String[]{});
    }

    public static void main(String[] args) {
        new BackendApplication().main();
    }
}
