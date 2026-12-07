package com.andrew.expensetracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ExpenseController {

    @GetMapping("/")
    public String home(Model model)
            throws Exception {

        FirestoreExpenseDAO dao =
                new FirestoreExpenseDAO();

        model.addAttribute(
                "expenseCount",
                dao.getExpenseCount());

        model.addAttribute(
                "totalSpending",
                String.format("₦%,.2f",
                        dao.getTotalSpending()));

        model.addAttribute(
                "averageExpense",
                String.format("₦%,.2f",
                        dao.getAverageExpense()));

        return "index";
    }

    @GetMapping("/expenses")
    public String expenses(Model model)
            throws Exception {

        FirestoreExpenseDAO dao =
                new FirestoreExpenseDAO();

        model.addAttribute(
                "expenses",
                dao.getAllExpenses());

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

        FirestoreExpenseDAO dao =
                new FirestoreExpenseDAO();

        dao.addExpense(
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

        FirestoreExpenseDAO dao =
                new FirestoreExpenseDAO();

        dao.deleteExpense(id);

        return "redirect:/expenses";
    }

    @GetMapping("/expenses/edit/{id}")
    public String editExpense(
            @org.springframework.web.bind.annotation.PathVariable
            String id,
            Model model)
            throws Exception {

        FirestoreExpenseDAO dao =
                new FirestoreExpenseDAO();

        Expense expense =
                dao.getExpenseById(id);

        model.addAttribute(
                "expense",
                expense);

        return "expense-edit";
    }

    @PostMapping("/expenses/update")
    public String updateExpense(
            @ModelAttribute Expense expense)
            throws Exception {

        FirestoreExpenseDAO dao =
                new FirestoreExpenseDAO();

        dao.updateExpense(
                expense.getFirestoreId(),
                expense.getDescription(),
                expense.getAmount(),
                String.valueOf(expense.getCategoryId()));

        return "redirect:/expenses";
    }

}
