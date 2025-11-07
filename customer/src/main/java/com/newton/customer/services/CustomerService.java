package com.newton.customer.services;

import com.newton.customer.dto.CustomerRequest;
import com.newton.customer.dto.CustomerResponse;
import com.newton.customer.entities.Customer;
import com.newton.customer.mappers.CustomerMapper;
import com.newton.customer.repositories.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;


    @Transactional(readOnly = true)
    public List<CustomerResponse> getAll() {
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::customerToCustomerResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<CustomerResponse> findById(Long id) {
        return customerRepository.findById(id)
                .map(customerMapper::customerToCustomerResponse);
    }

    @Transactional(readOnly = true)
    public List<CustomerResponse> findByIds(List<Long> id) {
        return customerRepository.findByIds(id)
                .stream()
                .map(customerMapper::customerToCustomerResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Page<CustomerResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        return customerRepository.findAll(pageable)
                .map(customerMapper::customerToCustomerResponse);
    }

    @Transactional
    public void save(CustomerRequest customerRequest) {
        customerRepository.save(customerMapper.customerRequestToCustomer(customerRequest));
    }

    @Transactional
    public void update(Long id, CustomerRequest customerRequest) {
        Customer customer = customerMapper.customerRequestToCustomer(customerRequest);
        customer.setId(id);
        customerRepository.save(customer);
    }

    @Transactional
    public void delete(Long id) {
        customerRepository.deleteById(id);
    }

}
