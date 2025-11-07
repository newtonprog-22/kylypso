package com.newton.customer.repositories;

import com.newton.customer.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("select c from Customer c where c.id in :ids")
    List<Customer> findByIds(@Param("ids") List<Long> ids);

}
