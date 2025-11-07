package com.newton.production_request.repositories;

import com.newton.production_request.entities.Request;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RequestRepository extends JpaRepository<Request,Long> {

    Page<Request> findByRequesterId(Long requesterId, Pageable pageable);

    @Modifying
    @Query("update Request r set r.status=:status where r.id=:id and r.status!='Canceled' and r.status!= 'Completed'")
    void updateStatus(@Param("id") Long id, @Param("status") String status);

    @Modifying
    @Query("update Request r set r.status='Canceled' where r.id=:id and r.status!= 'Completed'")
    void cancelStatus(@Param("id") Long id);

}
