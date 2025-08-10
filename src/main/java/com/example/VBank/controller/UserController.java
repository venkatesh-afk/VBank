package com.example.VBank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.VBank.entity.User;
import com.example.VBank.service.UserService;


@Controller
@RequestMapping("/userList")
public class UserController {
    
    @Autowired
    private UserService userService;

    @GetMapping
    public String viewUsers(Model model){
        model.addAttribute("customers", userService.getAllUser());
        return "userList";
    }

    @GetMapping("/addNewUser")
    public String addUser(Model model){
        model.addAttribute("user", new User());
        return "add-user";
    }

    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") User user){
        userService.saveUser(user);
        return "redirect:/userList";
    }

    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable("id") Long id, Model model){
        User user = userService.getUserById(id);
        model.addAttribute("user",user);
        return "edit-user";
    }

    @GetMapping("/delete/{id}")
	public String deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
        return "redirect:/userList";
	}
}
