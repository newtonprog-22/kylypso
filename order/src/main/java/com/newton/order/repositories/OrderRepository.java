package com.newton.order.repositories;

import com.newton.order.entities.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Modifying
    @Query("UPDATE Order o SET o.status = :status WHERE o.id = :id and o.status!='CANCELED'")
    void updateStatus(@Param("id") Long id, @Param("status") String status);

    @Modifying
    @Query("UPDATE Order o SET o.status = 'ON_PROCCESS' WHERE o.id = :id and o.status='PENDING'")
    void updateAsOnProcess(@Param("id") Long id);

    @Modifying
    @Query("UPDATE Order o SET o.status = 'Canceled' WHERE o.id = :id and o.salesId=:salesId")
    void cancelStatus(@Param("id") Long id,  @Param("salesId") Long salesId);

    Page<Order> findAllBySalesId(Long salesId, Pageable pageable);

    Optional<Order> findByIdAndSalesId(Long id, Long salesId);

}
