package com.example.weblogin.controller;

import com.example.weblogin.model.User;
import com.example.weblogin.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserRepository repo;

    public AuthController(UserRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String email,
                          @RequestParam String password,
                          Model model) {

        User user = repo.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            model.addAttribute("name", user.getName());
            return "welcome";
        }

        model.addAttribute("error", "Correo o contraseña incorrectos");
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@RequestParam String email,
                             @RequestParam String name,
                             @RequestParam Integer age,
                             @RequestParam String gender,
                             @RequestParam String password,
                             Model model) {

        if (repo.findByEmail(email) != null) {
            model.addAttribute("error", "Ese correo ya está registrado");
            return "register";
        }

        User u = new User();
        u.setEmail(email);
        u.setName(name);
        u.setAge(age);
        u.setGender(gender);
        u.setPassword(password);

        repo.save(u);

        return "redirect:/login";
    }
}
