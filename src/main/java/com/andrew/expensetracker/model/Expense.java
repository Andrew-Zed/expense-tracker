package com.andrew.expensetracker.model;

/**
 * Expense data used by the web forms and Firestore repository.
 */
public class Expense {

    private int id;
    private String description;
    private double amount;
    private int categoryId;

    private String categoryName;

    private String firestoreId;

    public Expense() {
    }

    public Expense(int id, String description, double amount, int categoryId) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.categoryId = categoryId;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getFirestoreId() {
        return firestoreId;
    }

    public void setFirestoreId(String firestoreId) {
        this.firestoreId = firestoreId;
    }

    @Override
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", amount=" + amount +
                ", categoryId=" + categoryId +
                '}';
    }

}
