package com.andrew.expensetracker;

import com.andrew.expensetracker.config.FirebaseConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

/**
 * Bootstraps the Spring Boot expense tracker after Firebase is configured.
 */
@SpringBootApplication
public class ExpenseTrackerApplication {

    /**
     * Initializes Firebase and starts the web application.
     *
     * @param args command-line arguments passed to Spring Boot
     * @throws IOException if the Firebase service-account file cannot be read
     */
    public static void main(String[] args) throws IOException {
        FirebaseConfig.initializeFirebase();

        SpringApplication.run(
                ExpenseTrackerApplication.class,
                args);
    }

}
