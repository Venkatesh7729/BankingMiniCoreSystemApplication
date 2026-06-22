package com.banking.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.banking.exception.Constants;
import com.banking.dto.CustomerDto;
import com.banking.entity.Customer;
import com.banking.exception.ResourceNotFoundException;
import com.banking.repository.CustomerRepository;

@Service
public class CustomerServiceImpl
        implements CustomerService {

    private static final Logger log =
            LoggerFactory.getLogger(
                    CustomerServiceImpl.class);

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(
            CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerDto createCustomer(
            CustomerDto dto) {

        log.info("Creating Customer");

        Customer customer = Customer.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .mobileNo(dto.getMobileNo())
                .createdDate(LocalDateTime.now())
                .build();

        customer = customerRepository.save(customer);

        dto.setCustomerId(customer.getCustomerId());

        log.info("Customer Created Successfully");

        return dto;
    }

    @Override
    public CustomerDto getCustomerById(
            Long customerId) {

        Customer customer =
                customerRepository.findById(customerId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        Constants.CUSTOMER_NOT_FOUND));

        return mapToDto(customer);
    }

    @Override
    public List<CustomerDto> getAllCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerDto updateCustomer(
            Long customerId,
            CustomerDto dto) {

        Customer customer =
                customerRepository.findById(customerId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        Constants.CUSTOMER_NOT_FOUND));

        customer.setFirstName(dto.getFirstName());
        customer.setLastName(dto.getLastName());
        customer.setEmail(dto.getEmail());
        customer.setMobileNo(dto.getMobileNo());

        customerRepository.save(customer);

        return mapToDto(customer);
    }

    @Override
    public void deleteCustomer(
            Long customerId) {

        Customer customer =
                customerRepository.findById(customerId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        Constants.CUSTOMER_NOT_FOUND));

        customerRepository.delete(customer);

        log.info("Customer Deleted");
    }

    private CustomerDto mapToDto(
            Customer customer) {

        CustomerDto dto =
                new CustomerDto();

        dto.setCustomerId(
                customer.getCustomerId());

        dto.setFirstName(
                customer.getFirstName());

        dto.setLastName(
                customer.getLastName());

        dto.setEmail(
                customer.getEmail());

        dto.setMobileNo(
                customer.getMobileNo());

        return dto;
    }
}