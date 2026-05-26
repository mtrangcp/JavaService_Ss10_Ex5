package com.btvn.ss10ex5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
class InventoryService {
    public void updateInventory(String orderCode) {
        log.info("Bước 3: Tiến hành trừ số lượng hàng hóa tồn kho cho đơn: {}", orderCode);

        throw new RuntimeException("Inventory Update Failed - Kho hàng hết sản phẩm hoặc bị nghẽn!");
    }
}