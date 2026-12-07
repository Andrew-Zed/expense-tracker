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

/**
 * Configures Firebase Admin and provides access to Firestore.
 */
public class FirebaseConfig {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(FirebaseConfig.class);

    /**
     * Initializes Firebase.
     */
    /**
     * Initializes the default Firebase app from the local service account.
     *
     * @throws IOException if the service-account file cannot be read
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
    /**
     * Returns the Firestore client for the initialized Firebase app.
     *
     * @return Firestore client
     */
    public static Firestore getFirestore() {

        return FirestoreClient.getFirestore();

    }

}
