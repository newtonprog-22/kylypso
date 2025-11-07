package com.newton.customer.controllers;

import com.newton.customer.dto.CustomerRequest;
import com.newton.customer.dto.CustomerResponse;
import com.newton.customer.services.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customer")
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    public List<CustomerResponse> getAllCustomers() {
        return customerService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<CustomerResponse> findById(@PathVariable Long id) {
        return customerService.findById(id);
    }

    @PostMapping("/find-by-ids")
    public List<CustomerResponse> findByIds(@RequestBody List<Long> ids) {
        return customerService.findByIds(ids);
    }

    @GetMapping("/paginated")
    public Page<CustomerResponse> getAllCustomersPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return customerService.getAll(page, size);
    }

    @PostMapping
    public void save(@Valid @RequestBody CustomerRequest customerRequest) {
        customerService.save(customerRequest);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @Valid @RequestBody CustomerRequest customerRequest) {
        customerService.update(id, customerRequest);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        customerService.delete(id);
    }

}
