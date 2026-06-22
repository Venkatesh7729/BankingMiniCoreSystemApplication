package com.banking.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.banking.dto.CustomerDto;
import com.banking.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(
            CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public CustomerDto createCustomer(
            @Valid
            @RequestBody
            CustomerDto customerDto) {

        return service.createCustomer(
                customerDto);
    }

    @GetMapping("/{id}")
    public CustomerDto getCustomer(
            @PathVariable Long id) {

        return service.getCustomerById(id);
    }

    @GetMapping
    public List<CustomerDto> getAllCustomers() {

        return service.getAllCustomers();
    }

    @PutMapping("/{id}")
    public CustomerDto updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerDto dto) {

        return service.updateCustomer(
                id,
                dto);
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(
            @PathVariable Long id) {

        service.deleteCustomer(id);

        return "Customer Deleted Successfully";
    }
}