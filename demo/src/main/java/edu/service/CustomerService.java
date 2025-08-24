package edu.service;

import edu.model.Customer;
import edu.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Customer register(Customer customer) {

        customer.setPassword(passwordEncoder.encode(customer.getPassword()));

        customer.setRole(Customer.Role.USER);
        return customerRepository.save(customer);
    }

    public Customer findByUsername(String username) {
        return customerRepository.findByUsername(username).orElse(null);
    }
    public Customer login(String username, String rawPassword) {
        Optional<Customer> optional = customerRepository.findByUsername(username);
        if (optional.isPresent()) {
            Customer customer = optional.get();
            if (passwordEncoder.matches(rawPassword, customer.getPassword())) {
                return customer;
            }
        }
        return null;
    }
}
