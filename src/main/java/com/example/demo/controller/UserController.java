package com.example.demo.controller;

import com.example.demo.dto.User;
//import com.example.demo.service.UserService;
import com.example.demo.service.UserServiceImpl;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserServiceImpl userService;

    @GetMapping("/")
    public String indexPage() {
        return "index"; // index.jsp
    }

    @PostMapping("/index")
    public String login(@RequestParam String input,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userService.loginByEmailOrPhone(input, password);
        if (user != null) {
            session.setAttribute("loggedUser", user);
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "index";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User loggedUser = (User) session.getAttribute("loggedUser");
        if (loggedUser == null) return "redirect:/";
        model.addAttribute("users", userService.getUsersAddedBy(loggedUser.getId()));
//        model.addAttribute("users", userService.getAllUsers());
        return "dashboard";
    }

    @GetMapping("/addUser")
    public String addUserPage() {
        return "addUser";
    }

    @PostMapping("/addUser")
    public String addUser(@RequestParam String email,
                          @RequestParam String phone,
                          @RequestParam String password,
                          HttpSession session) {
        User loggedUser = (User) session.getAttribute("loggedUser");
        if (loggedUser != null) {
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setPhone(phone);
            newUser.setPassword(password);
            newUser.setAddedBy(loggedUser.getId());
            userService.addUser(newUser);
        }
        return "redirect:/dashboard";
    }
    
    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/dashboard";
    }
    
    @GetMapping("/editUser/{id}")
    public String editUser(@PathVariable Long id, Model model) {
        User user = userService.editUser(id);
        model.addAttribute("user", user);
        return "editUser";
    }
    
    @PostMapping("/updateUser")
    public String updateUser(@ModelAttribute User user) {
        User existingUser = userService.editUser(user.getId());
        user.setAddedBy(existingUser.getAddedBy());
        userService.updateUser(user);
        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}