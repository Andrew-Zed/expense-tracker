package com.andrew.expensetracker.repository;

import com.andrew.expensetracker.config.DatabaseManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

/**
 * Legacy SQLite data access retained from the earlier project module.
 */
public class ExpenseDAO {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ExpenseDAO.class);

    /**
     * Adds a category.
     */
    public void addCategory(String categoryName) {
        String sql =
                "INSERT INTO categories(name) VALUES(?)";

        try (
                Connection connection = DatabaseManager.getConnection();

                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, categoryName);
            statement.executeUpdate();

        } catch (SQLException e) {
            LOGGER.error("Failed to add expense category to SQLite.", e);
        }

    }

    /**
     * Adds expense.
     */
    public void addExpense(
            String description,
            double amount,
            int categoryId) {

        String sql =
                """
                INSERT INTO expenses(
                description,
                amount,
                category_id)
                VALUES(?,?,?)
                """;

        try (
                Connection connection = DatabaseManager.getConnection();

                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, description);
            statement.setDouble(2, amount);
            statement.setInt(3, categoryId);

            statement.executeUpdate();

            LOGGER.info("Expense added to SQLite.");

        } catch (SQLException e) {
            LOGGER.error("Failed to add expense to SQLite.", e);
        }

    }

    /**
     * Retrieve expenses using JOIN.
     */
    public void viewExpenses() {

        String sql =
                """
                SELECT
                e.id,
                e.description,
                e.amount,
                c.name
                FROM expenses e
                JOIN categories c
                ON e.category_id = c.id
                """;

        try (
                Connection connection = DatabaseManager.getConnection();

                Statement statement = connection.createStatement();

                ResultSet rs = statement.executeQuery(sql)
        ) {

            int expenseCount = 0;
            while (rs.next()) {
                expenseCount++;
            }
            LOGGER.info("Retrieved {} expenses from SQLite.", expenseCount);

        } catch (SQLException e) {
            LOGGER.error("Failed to retrieve expenses from SQLite.", e);
        }

    }

    /**
     * Update expense.
     */
    public void updateExpense(int id,String description, double amount) {

        String sql =
                """
                UPDATE expenses
                SET description = ?,
                    amount = ?
                WHERE id = ?
                """;

        try (
                Connection connection = DatabaseManager.getConnection();

                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, description);
            statement.setDouble(2, amount);
            statement.setInt(3, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                LOGGER.info("Expense updated in SQLite.");
            } else {
                LOGGER.warn("No SQLite expense was found to update.");
            }
        } catch (SQLException e) {
            LOGGER.error("Failed to update expense in SQLite.", e);
        }
    }

    /**
     * Delete expense.
     */
    public void deleteExpense(int id) {
        String sql = "DELETE FROM expenses WHERE id = ?";

        try (
                Connection connection = DatabaseManager.getConnection();

                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                LOGGER.info("Expense deleted from SQLite.");
            } else {
                LOGGER.warn("No SQLite expense was found to delete.");
            }

        } catch (SQLException e) {
            LOGGER.error("Failed to delete expense from SQLite.", e);
        }

    }

    /**
     * Expense summary.
     */
    public void showSummary() {

        String sql =
                """
                SELECT
                SUM(amount) AS total,
                AVG(amount) AS average
                FROM expenses
                """;

        try (
                Connection connection = DatabaseManager.getConnection();

                Statement statement = connection.createStatement();

                ResultSet rs = statement.executeQuery(sql)
        ) {

            if (rs.next()) {
                LOGGER.debug("SQLite expense summary generated.");
            }

        } catch (SQLException e) {
            LOGGER.error("Failed to generate SQLite expense summary.", e);
        }

    }

}