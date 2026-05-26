package com.website.v1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.website.v1.model.LoginForm;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

@Controller
public class LoginController {

    String url = "jdbc:sqlite:website.db";

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "login";
    }

    @PostMapping("/login")
    public String loginSubmit(@ModelAttribute LoginForm loginForm, Model model) {

        System.out.println(loginForm.getUsername());
        System.out.println(loginForm.getPassword());
        String username = loginForm.getUsername();
        String password = loginForm.getPassword();
        try {
            Connection conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement();
            String sql = "SELECT * FROM users WHERE username='" + username + "' AND password='" + password + "'";
            if (conn != null) {
                System.out.println("Connected to SQLite!");
                ResultSet rs = stmt.executeQuery(sql);
                if(rs.next()) {
                    String abc = rs.getString("username");
                    System.out.println(abc);
                    if (abc != null) {
                        return "redirect:/dashboard";
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        model.addAttribute("error", "Invalid username or password");
        return "login";
    }
}
