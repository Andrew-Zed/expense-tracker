package com.andrew.expensetracker.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Provides connections and initialization for the retained SQLite database.
 */
public class DatabaseManager {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(DatabaseManager.class);

    private static final String DB_URL =
            "jdbc:sqlite:expense_tracker.db";

    /**
     * Opens a connection to the local SQLite database.
     *
     * @return an open SQLite connection
     * @throws SQLException if a database connection cannot be opened
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);

    }

    /**
     * Creates the SQLite tables if they do not already exist.
     */
    public static void initializeDatabase() {

        String categoryTable =
                """
                CREATE TABLE IF NOT EXISTS categories (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL
                );
                """;

        String expenseTable =
                """
                CREATE TABLE IF NOT EXISTS expenses (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    description TEXT NOT NULL,
                    amount REAL NOT NULL,
                    category_id INTEGER,
                    FOREIGN KEY(category_id)
                    REFERENCES categories(id)
                );
                """;

        try (
                Connection connection = getConnection();
                Statement statement = connection.createStatement()
        ) {
            statement.execute(categoryTable);
            statement.execute(expenseTable);

            LOGGER.info("SQLite database initialized.");
        } catch (SQLException e) {
            LOGGER.error("Failed to initialize the SQLite database.", e);
        }

    }

}
