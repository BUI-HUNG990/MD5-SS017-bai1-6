package edu.controller;

import edu.model.Customer;
import edu.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "register";
    }


    @PostMapping("/register")
    public String register(@ModelAttribute("customer") Customer customer, Model model) {
        if (customerService.findByUsername(customer.getUsername()) != null) {
            model.addAttribute("error", "Username already exists!");
            return "register";
        }
        customerService.register(customer);
        return "redirect:/auth/login";
    }
}
