package com.expense;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ExpenseRepository repo;

    // HOME + FILTER + SESSION 🔥
    @GetMapping("/")
    public String home(@RequestParam(required = false) String category,
                       Model model,
                       HttpSession session) {

        // session check
        String user = (String) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        List<Expense> expenses;

        System.out.println("CATEGORY FILTER: " + category);

        // 🔥 FILTER LOGIC
        if (category != null && !category.isEmpty()) {
            expenses = repo.findByCategoryIgnoreCase(category);
        } else {
            expenses = repo.findAll();
        }

        model.addAttribute("expenses", expenses);
        model.addAttribute("user", user);

        int total = expenses.stream()
                .mapToInt(Expense::getAmount)
                .sum();

        model.addAttribute("total", total);

        return "index";
    }

    // ADD EXPENSE
    @PostMapping("/add")
    public String addExpense(@RequestParam int amount,
                             @RequestParam String category,
                             @RequestParam String date,
                             @RequestParam(required = false) String description) {

        Expense e = new Expense();
        e.setAmount(amount);
        e.setCategory(category);
        e.setDate(LocalDate.parse(date));
        e.setDescription(description);

        repo.save(e);

        return "redirect:/";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteExpense(@PathVariable int id) {
        repo.deleteById(id);
        return "redirect:/";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String editExpense(@PathVariable int id, Model model) {

        Expense expense = repo.findById(id).orElse(null);

        if (expense == null) {
            return "redirect:/";
        }

        model.addAttribute("expense", expense);
        return "edit";
    }

    // UPDATE
    @PostMapping("/update")
    public String updateExpense(@RequestParam int id,
                                @RequestParam int amount,
                                @RequestParam String category,
                                @RequestParam String date,
                                @RequestParam(required = false) String description) {

        Expense e = repo.findById(id).orElse(new Expense());

        e.setId(id);
        e.setAmount(amount);
        e.setCategory(category);
        e.setDate(LocalDate.parse(date));
        e.setDescription(description);

        repo.save(e);

        return "redirect:/";
    }
}