package com.sat.tmf.tkt.tktbooking.controller;

import com.sat.tmf.tkt.tktbooking.services.UserService;
import com.sat.tmf.tkt.tktbooking.dto.CreateUserDTO;
import com.sat.tmf.tkt.tktbooking.entity.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @RequestMapping(value="/test", method = RequestMethod.GET)
    public String testMethod(@RequestParam("uname") String userName) {
        System.out.println("This is a testMethod() @UserController");
        System.out.println("User Name: " + userName);
        return null;
    }

    @RequestMapping(value="/test", method = RequestMethod.POST)
    public String testPostMethod(@RequestParam("uname") String userName) {
        System.out.println("This is a testMethod() @UserController");
        System.out.println("User Name: " + userName);
        return null;
    }

    @RequestMapping(value="/addNew", method = RequestMethod.POST)
    public String registerNewUser(@RequestBody CreateUserDTO user) {
        User userResp = userService.registerNewUser(user);
        System.out.println(userResp.getId());
        return null;
    }

    @RequestMapping(value="/allUsers", method = RequestMethod.GET)
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/searchUserByName")
    public List<User> getUserByFirstName(@RequestParam("fName") String firstName){
        System.out.println(userService.getUserById(firstName).size());
        return (List<User>) userService.getUserById(firstName);
    }

    @GetMapping("/search")
    public String searchUsers(@RequestParam("name") String name, Model model) {
        List<User> users = userService.searchUsers(name);
        model.addAttribute("users", users);
        model.addAttribute("searchName", name);
        return "search_user";
    }

    @GetMapping("/newUserRegister")
    public String showRegPage() {
        return "user_register";
    }
}
