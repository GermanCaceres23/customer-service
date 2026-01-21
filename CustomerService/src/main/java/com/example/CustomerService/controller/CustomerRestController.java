package com.example.CustomerService.controller;


import com.example.CustomerService.entities.Customer;
import com.example.CustomerService.model.Post;
import com.example.CustomerService.repository.ICustomerRepository;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CustomerRestController {
    private ICustomerRepository customerRepository;
    private RestClient restClient;
    public CustomerRestController(ICustomerRepository customerRepository,
                                  RestClient.Builder restClient) {
        this.customerRepository = customerRepository;
        this.restClient = restClient
                .baseUrl("https://jsonplaceholder.typicode.com")
                .build();
    }
    @GetMapping("/customers")
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    @GetMapping("/posts")
    public List<Post> allPosts(){
        return restClient.get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Post>>() {});
    }

}
