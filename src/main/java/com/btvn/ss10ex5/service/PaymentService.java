package com.btvn.ss10ex5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
class PaymentService {
    public void processPayment(String orderCode, Double amount) {
        log.info("Bước 2: Tiến hành khấu trừ số tiền {} từ ví khách hàng cho đơn: {}", amount, orderCode);
    }
}