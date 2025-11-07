package com.newton.customer.mappers;

import com.newton.customer.dto.CustomerRequest;
import com.newton.customer.dto.CustomerResponse;
import com.newton.customer.entities.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    CustomerResponse customerToCustomerResponse(Customer customer);
    Customer customerRequestToCustomer(CustomerRequest customerRequest);

}
