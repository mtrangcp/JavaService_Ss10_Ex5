package com.btvn.ss10ex5.controller;

import com.btvn.ss10ex5.model.dto.ApiDataResponse;
import com.btvn.ss10ex5.model.entity.Order;
import com.btvn.ss10ex5.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/orders/checkout")
    public ResponseEntity<ApiDataResponse<Order>> checkout(@RequestBody Map<String, Object> body) {
        String orderCode = body.get("orderCode").toString();
        Double amount = Double.valueOf(body.get("amount").toString());

        try {
            Order result = orderService.checkout(orderCode, amount);

            ApiDataResponse<Order> response = ApiDataResponse.<Order>builder()
                    .success(true)
                    .message("Chuỗi tiến trình xử lý đơn hàng hoàn tất THÀNH CÔNG.")
                    .data(result)
                    .httpStatus(HttpStatus.OK)
                    .build();
            return ResponseEntity.ok(response);

        } catch (Exception ex) {
            ApiDataResponse<Order> response = ApiDataResponse.<Order>builder()
                    .success(false)
                    .message("Quá trình xử lý chuỗi đơn hàng thất bại tại hệ thống.")
                    .error(ex.getMessage())
                    .httpStatus(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}