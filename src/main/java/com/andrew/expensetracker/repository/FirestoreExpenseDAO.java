package com.andrew.expensetracker.repository;

import com.andrew.expensetracker.config.FirebaseConfig;
import com.andrew.expensetracker.model.Expense;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Handles Firestore CRUD operations for expenses.
 */
@Repository
public class FirestoreExpenseDAO {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(FirestoreExpenseDAO.class);

    private final Firestore db;

    /**
     * Creates DAO and obtains Firestore instance.
     */
    public FirestoreExpenseDAO() {

        db = FirebaseConfig.getFirestore();

    }

    /**
     * Creates a new expense document in Firestore.
     */
    public void addExpense(String description, double amount, String categoryId) throws Exception {

        Map<String, Object> expense = new HashMap<>();

        expense.put("description", description);

        expense.put("amount", amount);

        expense.put("categoryId", categoryId);

        db.collection("expenses")
                .add(expense)
                .get();

        LOGGER.info("Expense saved to Firestore.");
    }

    /**
     * Retrieves all expense documents from Firestore.
     */
    public void viewExpenses() throws Exception {

        ApiFuture<QuerySnapshot> future = db.collection("expenses").get();

        QuerySnapshot snapshot = future.get();

        if (snapshot.isEmpty()) {
            LOGGER.info("No expenses found in Firestore.");
            return;
        }

        LOGGER.info("Retrieved {} expenses from Firestore.", snapshot.size());
    }

    /**
     * Updates an existing expense document in Firestore.
     */
    public void updateExpense(String documentId, String description, double amount) throws Exception {
        updateExpense(documentId, description, amount, null);
    }

    public void updateExpense(
            String documentId,
            String description,
            double amount,
            String categoryId) throws Exception {

        String id = documentId.trim();
        if (id.isEmpty()) {
            LOGGER.warn("Cannot update an expense without a document ID.");
            return;
        }

        DocumentReference document = db.collection("expenses").document(id);
        if (!document.get().get().exists()) {
            LOGGER.warn("No Firestore expense was found to update.");
            return;
        }

        Map<String, Object> updates = new HashMap<>();
        updates.put("description", description);
        updates.put("amount", amount);
        if (categoryId != null) {
            updates.put("categoryId", categoryId);
        }
        document.update(updates).get();

        LOGGER.info("Expense updated in Firestore.");

    }

    /**
     * Deletes an existing expense document from Firestore.
     */
    public void deleteExpense(String documentId) throws Exception {
        String id = documentId.trim();
        if (id.isEmpty()) {
            LOGGER.warn("Cannot delete an expense without a document ID.");
            return;
        }

        DocumentReference document = db.collection("expenses").document(id);
        if (!document.get().get().exists()) {
            LOGGER.warn("No Firestore expense was found to delete.");
            return;
        }

        document.delete().get();

        LOGGER.info("Expense deleted from Firestore.");

    }


    /**
     * Displays total and average
     * expense values.
     */
    public void showSummary() throws Exception {

        ApiFuture<QuerySnapshot> future = db.collection("expenses").get();

        QuerySnapshot snapshot = future.get();

        double total = 0;

        int count = 0;

        for (DocumentSnapshot doc : snapshot.getDocuments()) {

            Object value = doc.get("amount");
            if (value instanceof Number amount) {
                total += amount.doubleValue();
                count++;
            }
        }

        double average = count > 0
                        ? total / count
                        : 0;

        LOGGER.info("Expense summary generated for {} expense records.", count);
    }

    /**
     * Returns all expenses for the web application.
     */
    public List<Expense> getAllExpenses() throws Exception {

        ApiFuture<QuerySnapshot> future =
                db.collection("expenses").get();

        QuerySnapshot snapshot =
                future.get();

        List<Expense> expenses =
                new ArrayList<>();

        int index = 1;

        for (DocumentSnapshot doc : snapshot.getDocuments()) {

            String description =
                    doc.getString("description");

            String categoryId =
                    doc.getString("categoryId");

            Object amountObj =
                    doc.get("amount");

            double amount = 0;

            if (amountObj instanceof Number number) {
                amount = number.doubleValue();
            }

            Expense expense =
                    new Expense(
                            index++,
                            description,
                            amount,
                            0
                    );

            expense.setFirestoreId(
                    doc.getId());

            if ("1".equals(categoryId)) {

                expense.setCategoryName("Food");

            } else if ("2".equals(categoryId)) {

                expense.setCategoryName("Transportation");

            } else if ("3".equals(categoryId)) {

                expense.setCategoryName("Entertainment");

            } else if ("4".equals(categoryId)) {

                expense.setCategoryName("Shopping");

            } else {

                expense.setCategoryName("Unknown");

            }

            expenses.add(expense);
        }

        return expenses;
    }

    public double getTotalSpending() throws Exception {

        ApiFuture<QuerySnapshot> future =
                db.collection("expenses").get();

        QuerySnapshot snapshot =
                future.get();

        double total = 0;

        for (DocumentSnapshot doc : snapshot.getDocuments()) {

            Object value = doc.get("amount");

            if (value instanceof Number amount) {

                total += amount.doubleValue();

            }
        }

        return total;
    }

    public int getExpenseCount() throws Exception {

        ApiFuture<QuerySnapshot> future =
                db.collection("expenses").get();

        QuerySnapshot snapshot =
                future.get();

        return snapshot.size();
    }

    public double getAverageExpense() throws Exception {

        ApiFuture<QuerySnapshot> future =
                db.collection("expenses").get();

        QuerySnapshot snapshot =
                future.get();

        if (snapshot.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (DocumentSnapshot doc : snapshot.getDocuments()) {

            Object value = doc.get("amount");

            if (value instanceof Number amount) {
                total += amount.doubleValue();
            }
        }

        return total / snapshot.size();
    }

    public Expense getExpenseById(String documentId)
            throws Exception {

        DocumentSnapshot doc =
                db.collection("expenses")
                        .document(documentId)
                        .get()
                        .get();

        if (!doc.exists()) {

            return null;

        }

        Expense expense =
                new Expense();

        expense.setFirestoreId(
                documentId);

        expense.setDescription(
                doc.getString("description"));

        Object amountObj =
                doc.get("amount");

        if (amountObj instanceof Number number) {

            expense.setAmount(
                    number.doubleValue());

        }

        String categoryId =
                doc.getString("categoryId");

        if(categoryId != null){

            expense.setCategoryId(
                    Integer.parseInt(categoryId));

        }

        return expense;
    }

}
