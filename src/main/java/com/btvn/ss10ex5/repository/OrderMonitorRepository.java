package com.btvn.ss10ex5.repository;

import com.btvn.ss10ex5.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderMonitorRepository extends JpaRepository<Order, Long> {
}
