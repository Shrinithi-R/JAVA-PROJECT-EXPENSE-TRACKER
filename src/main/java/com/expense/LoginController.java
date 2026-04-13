package com.expense;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    // LOGIN PAGE
    @GetMapping("/login")
    public String loginPage(HttpSession session) {

        // if already logged in → go home
        if (session.getAttribute("user") != null) {
            return "redirect:/";
        }

        return "login";
    }

    // LOGIN SUBMIT
    @PostMapping("/login")
    public String doLogin(@RequestParam String email,
                          @RequestParam String password,
                          HttpSession session) {

        System.out.println("LOGIN EMAIL: " + email);

        // 🔥 simple login check (demo)
        if (email == null || password == null) {
            return "redirect:/login";
        }

        // store user in session 🔥
        session.setAttribute("user", email);

        return "redirect:/";
    }

    // SIGNUP PAGE
    @GetMapping("/signup")
    public String signupPage(HttpSession session) {

        if (session.getAttribute("user") != null) {
            return "redirect:/";
        }

        return "signup";
    }

    // SIGNUP SUBMIT
    @PostMapping("/signup")
    public String doSignup(@RequestParam String name,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String confirmPassword) {

        System.out.println("SIGNUP NAME: " + name);
        System.out.println("SIGNUP EMAIL: " + email);

        // after signup → go login page
        return "redirect:/login";
    }

    // LOGOUT 🔥 (NEW ADD)
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/login";
    }
}