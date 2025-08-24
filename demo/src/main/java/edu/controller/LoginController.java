package edu.controller;

import edu.model.Customer;
import edu.service.CustomerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private CustomerService customerService;


    public String showLoginForm() {
        return "login";
    }


    @PostMapping("/auth/login")
    public String processLogin(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model
    ) {
        Customer customer = customerService.login(username, password);

        if (customer == null) {
            model.addAttribute("error", "Sai tên đăng nhập hoặc mật khẩu!");
            return "login";
        }

        session.setAttribute("loggedInUser", customer);


        switch (customer.getRole()) {
            case ADMIN:
                return "redirect:/admin/dashboard";
            case USER:
            default:
                return "redirect:/home";
        }
    }
}

