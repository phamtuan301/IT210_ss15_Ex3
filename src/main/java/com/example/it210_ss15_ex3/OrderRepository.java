package com.example.it210_ss15_ex3;

import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findByUserIdAndStatus(
            Long userId,
            String status,
            Pageable pageable
    );

    Page<Order> findByUserId(
            Long userId,
            Pageable pageable
    );
}
