package com.example.expensetracker.controller;

import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.entity.User;
import com.example.expensetracker.service.ExpenseService;
import com.example.expensetracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@R
equestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;
    private final UserService userService;

    @PostMapping
    public Expense addExpense(@RequestBody Expense expense, Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        expense.setUser(user);
        return expenseService.addExpense(expense);
    }

    @GetMapping
    public List<Expense> getUserExpenses(Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        return expenseService.getExpensesByUser(user);
    }

    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
    }
}
