package com.btvn.ss10ex5.service;

import com.btvn.ss10ex5.model.entity.Order;
import com.btvn.ss10ex5.repository.OrderMonitorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderService {
    private final OrderMonitorRepository orderRepository;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    @Transactional(rollbackFor = Exception.class)
    public Order checkout(String orderCode, Double amount) {
        log.info("Bước 1: Tiếp nhận thông tin Checkout. Khởi tạo đơn hàng dạng PENDING. Code: {}", orderCode);

        Order order = new Order();
        order.setOrderCode(orderCode);
        order.setTotalAmount(amount);
        order.setStatus("PENDING");
        Order savedOrder = orderRepository.save(order);

        paymentService.processPayment(orderCode, amount);
        inventoryService.updateInventory(orderCode);

        savedOrder.setStatus("SUCCESS");
        return orderRepository.save(savedOrder);
    }
}
