package com.gp.payment_service.repository;

import com.gp.payment_service.entities.Payment;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {
    @Nullable Payment findByOrderId(Integer orderId);
}
