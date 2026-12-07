package com.andrew.expensetracker.controller;

import com.andrew.expensetracker.model.Expense;
import com.andrew.expensetracker.repository.FirestoreExpenseDAO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Handles browser requests for creating and managing expenses.
 */
@Controller
public class ExpenseController {

    private final FirestoreExpenseDAO expenseDAO;

    /**
     * Creates the controller with its Firestore-backed repository.
     *
     * @param expenseDAO repository used by the expense routes
     */
    public ExpenseController(FirestoreExpenseDAO expenseDAO) {
        this.expenseDAO = expenseDAO;
    }

    /**
     * Loads the dashboard summary.
     *
     * @param model view attributes for the dashboard
     * @return the dashboard template name
     * @throws Exception if Firestore cannot load the summary data
     */
    @GetMapping("/")
    public String home(Model model)
            throws Exception {

        model.addAttribute(
                "expenseCount",
                expenseDAO.getExpenseCount());

        model.addAttribute(
                "totalSpending",
                String.format("₦%,.2f",
                        expenseDAO.getTotalSpending()));

        model.addAttribute(
                "averageExpense",
                String.format("₦%,.2f",
                        expenseDAO.getAverageExpense()));

        return "index";
    }

    /**
     * Loads all expenses for the list view.
     *
     * @param model view attributes for the expense list
     * @return the expense-list template name
     * @throws Exception if Firestore cannot load the expenses
     */
    @GetMapping("/expenses")
    public String expenses(Model model)
            throws Exception {

        model.addAttribute(
                "expenses",
                expenseDAO.getAllExpenses());

        return "expenses";
    }

    /**
     * Opens a blank expense form.
     *
     * @param model view attributes for the form
     * @return the new-expense template name
     */
    @GetMapping("/expenses/new")
    public String newExpense(Model model) {

        model.addAttribute(
                "expense",
                new Expense());

        return "expense-form";
    }

    /**
     * Saves an expense submitted by the new-expense form.
     *
     * @param expense submitted expense fields
     * @return a redirect to the expense list
     * @throws Exception if Firestore cannot save the expense
     */
    @PostMapping("/expenses/save")
    public String saveExpense(
            @ModelAttribute Expense expense)
            throws Exception {

        expenseDAO.addExpense(
                expense.getDescription(),
                expense.getAmount(),
                String.valueOf(
                        expense.getCategoryId()));

        return "redirect:/expenses";
    }

    /**
     * Deletes the identified expense after the list-page confirmation.
     *
     * @param id Firestore document ID
     * @return a redirect to the expense list
     * @throws Exception if Firestore cannot delete the expense
     */
    @PostMapping("/expenses/delete/{id}")
    public String deleteExpense(
            @org.springframework.web.bind.annotation.PathVariable
            String id)
            throws Exception {

        expenseDAO.deleteExpense(id);

        return "redirect:/expenses";
    }

    /**
     * Loads an existing expense into the edit form.
     *
     * @param id Firestore document ID
     * @param model view attributes for the edit form
     * @return the edit-expense template name
     * @throws Exception if Firestore cannot retrieve the expense
     */
    @GetMapping("/expenses/edit/{id}")
    public String editExpense(
            @PathVariable String id,
            Model model)
            throws Exception {

        Expense expense =
                expenseDAO.getExpenseById(id);

        model.addAttribute(
                "expense",
                expense);

        return "expense-edit";
    }

    /**
     * Saves changes submitted by the edit form.
     *
     * @param expense updated expense fields
     * @return a redirect to the expense list
     * @throws Exception if Firestore cannot update the expense
     */
    @PostMapping("/expenses/update")
    public String updateExpense(
            @ModelAttribute Expense expense)
            throws Exception {

        expenseDAO.updateExpense(
                expense.getFirestoreId(),
                expense.getDescription(),
                expense.getAmount(),
                String.valueOf(expense.getCategoryId()));

        return "redirect:/expenses";
    }

}
