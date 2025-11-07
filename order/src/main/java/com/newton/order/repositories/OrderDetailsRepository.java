package com.newton.order.repositories;

import com.newton.order.dto.DetailWOrder;
import com.newton.order.entities.OrderDetails;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Long> {

    @Modifying
    @Query("update OrderDetails o set o.status=:status, o.remarks=:remarks where o.id=:id")
    void updateStatus(@Param("id") Long id, @Param("status") String status, @Param("remarks") String remarks);

    @Query("select count(o) > 0 from OrderDetails o where o.orderId = :orderId and o.status <> 'OUT_OF_STOCK'")
    boolean hasNonOutOfStock(@Param("orderId") Long orderId);

    @Query("""
    select new com.newton.order.dto.DetailWOrder(o, u.salesId, u.customerId, u.address)
    from OrderDetails o
    join Order u on u.id = o.orderId
    where o.status = 'FOR_DELIVERY'
    """)
    Page<DetailWOrder> getAllForDeliver(Pageable page);

    List<OrderDetails> findByOrderId(Long orderId);

    boolean existsByIdAndStatusNot(Long orderId, String status);

}
