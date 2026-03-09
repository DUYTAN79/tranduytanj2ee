package org.example._444.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           HttpSession session) {

        session.setAttribute("user", username);

        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {

        String user = (String) session.getAttribute("user");

        if (user == null) {
            return "redirect:/register";
        }

        model.addAttribute("username", user);

        return "home";
    }
}