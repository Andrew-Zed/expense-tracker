package com.andrew.expensetracker.controller;

import com.andrew.expensetracker.model.Expense;
import com.andrew.expensetracker.repository.FirestoreExpenseDAO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ExpenseController {

    private final FirestoreExpenseDAO expenseDAO;

    public ExpenseController(FirestoreExpenseDAO expenseDAO) {
        this.expenseDAO = expenseDAO;
    }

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

    @GetMapping("/expenses")
    public String expenses(Model model)
            throws Exception {

        model.addAttribute(
                "expenses",
                expenseDAO.getAllExpenses());

        return "expenses";
    }

    @GetMapping("/expenses/new")
    public String newExpense(Model model) {

        model.addAttribute(
                "expense",
                new Expense());

        return "expense-form";
    }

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

    @PostMapping("/expenses/delete/{id}")
    public String deleteExpense(
            @org.springframework.web.bind.annotation.PathVariable
            String id)
            throws Exception {

        expenseDAO.deleteExpense(id);

        return "redirect:/expenses";
    }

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
