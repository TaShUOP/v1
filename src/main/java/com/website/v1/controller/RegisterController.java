package com.website.v1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.website.v1.model.RegisterForm;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

@Controller
public class RegisterController {

    String url = "jdbc:sqlite:website.db";


    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        return "register";
    }

    @PostMapping("/register")
    public String registerSubmit(@ModelAttribute RegisterForm registerForm, Model model) {

        System.out.println(registerForm.getUsername());
        System.out.println(registerForm.getPassword());
        System.out.println(registerForm.getEmail());
        String username = registerForm.getUsername();
        String password = registerForm.getPassword();
        String email = registerForm.getEmail();
        try {
            Connection conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement();
            String sql = "INSERT INTO users(username, email, password) VALUES('" + username + "', '" + email + "', '" + password + "')";

            if (conn != null) {
                System.out.println("Connected to SQLite!");

                ResultSet rs = stmt.executeQuery(sql);
                //System.out.println(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        model.addAttribute("error", "You have been registered.");
        return "register";
    }
}
