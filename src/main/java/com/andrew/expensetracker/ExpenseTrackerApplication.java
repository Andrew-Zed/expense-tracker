package com.andrew.expensetracker;

import com.andrew.expensetracker.config.FirebaseConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@SpringBootApplication
public class ExpenseTrackerApplication {

    public static void main(String[] args) throws IOException {
        FirebaseConfig.initializeFirebase();

        SpringApplication.run(
                ExpenseTrackerApplication.class,
                args);
    }

}
