package com.newton.customer.services;

import com.newton.customer.dto.CustomerRequest;
import com.newton.customer.dto.CustomerResponse;
import com.newton.customer.entities.Customer;
import com.newton.customer.mappers.CustomerMapper;
import com.newton.customer.repositories.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTests {

    @Mock
    private CustomerRepository customerRepository;
    @InjectMocks
    private CustomerService customerService;
    @Mock
    private CustomerMapper customerMapper;

    @Test
    void shouldGetAllCustomers() {
        CustomerResponse customerReponse = createCustomerResponse();

        when(customerRepository.findAll()).thenReturn(List.of(createCustomer()));
        when(customerMapper.customerToCustomerResponse(any())).thenReturn(customerReponse);

        List<CustomerResponse> actual = customerService.getAll();

        assertThat(actual)
                .hasSize(1)
                .first()
                .usingRecursiveComparison()
                .isEqualTo(customerReponse);

        verify(customerRepository).findAll();
        verify(customerMapper).customerToCustomerResponse(any());
    }

    @Test
    void shouldGetAllCustomersPaginated() {
        int page = 0;
        int size = 2;

        List<Customer> customers = List.of(
                Customer.builder()
                        .id(1L)
                        .name("John Doe")
                        .email("john@example.com")
                        .phoneNumber("1234567890")
                        .address("123 Street")
                        .build(),
                Customer.builder()
                        .id(2L)
                        .name("Jane Smith")
                        .email("jane@example.com")
                        .phoneNumber("0987654321")
                        .address("456 Avenue")
                        .build()
        );

        Page<Customer> customerPage = new PageImpl<>(customers);

        when(customerRepository.findAll(PageRequest.of(page, size)))
                .thenReturn(customerPage);

        when(customerMapper.customerToCustomerResponse(any()))
                .thenAnswer(invocation -> {
                    Customer c = invocation.getArgument(0);
                    return CustomerResponse.builder()
                            .id(c.getId())
                            .name(c.getName())
                            .email(c.getEmail())
                            .phoneNumber(c.getPhoneNumber())
                            .address(c.getAddress())
                            .build();
                });

        Page<CustomerResponse> result = customerService.getAll(page, size);

        assertThat(result.getContent())
                .hasSize(2)
                .extracting(CustomerResponse::id, CustomerResponse::name)
                .containsExactly(
                        tuple(1L, "John Doe"),
                        tuple(2L, "Jane Smith")
                );

        verify(customerRepository).findAll(PageRequest.of(page, size));
        verify(customerMapper, times(2)).customerToCustomerResponse(any());
    }


    @Test
    void shouldSaveCustomer() {
        Customer customer = createCustomer();

        when(customerMapper.customerRequestToCustomer(any())).thenReturn(customer);
        when(customerRepository.save(any())).thenReturn(customer);

        customerService.save(createCustomerRequest());

        verify(customerRepository).save(any());
        verify(customerMapper).customerRequestToCustomer(any());
    }

    @Test
    void shouldUpdateCustomer() {
        Customer customer = createCustomer();

        when(customerMapper.customerRequestToCustomer(any())).thenReturn(customer);
        when(customerRepository.save(any())).thenReturn(customer);

        customerService.update(1L, createCustomerRequest());

        ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
        verify(customerRepository).save(customerCaptor.capture());

        Customer savedCustomer = customerCaptor.getValue();
        assertThat(savedCustomer)
                .usingRecursiveComparison()
                .isEqualTo(customer);

        verify(customerRepository).save(any());
        verify(customerMapper).customerRequestToCustomer(any());
    }

    @Test
    void shouldDeleteCustomerById() {
        Long customerId = 1L;
        doNothing().when(customerRepository).deleteById(customerId);

        customerService.delete(customerId);

        verify(customerRepository).deleteById(customerId);
    }

    private Customer createCustomer() {
        return Customer.builder()
                .id(1L)
                .name("customer")
                .email("customer@customer.com")
                .phoneNumber("09423424344")
                .address("address")
                .build();
    }

    private CustomerResponse createCustomerResponse() {
        return CustomerResponse.builder()
                .id(1L)
                .name("customer")
                .email("customer@customer.com")
                .phoneNumber("09423424344")
                .address("address")
                .build();
    }

    private CustomerRequest createCustomerRequest() {
        return CustomerRequest.builder()
                .name("customer")
                .email("customer@customer.com")
                .phoneNumber("09423424344")
                .address("address")
                .build();
    }

}
