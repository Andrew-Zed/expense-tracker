package com.andrew.expensetracker.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class FirebaseConfig {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(FirebaseConfig.class);

    /**
     * Initializes Firebase.
     */
    public static void initializeFirebase() throws IOException {
        try (FileInputStream serviceAccount =
                     new FileInputStream("firebase/service-account.json")) {
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(
                            GoogleCredentials.fromStream(
                                    serviceAccount))
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
                LOGGER.info("Firebase initialized successfully.");
            }
        }
    }

    /**
     * Returns Firestore instance.
     */
    public static Firestore getFirestore() {

        return FirestoreClient.getFirestore();

    }

}
