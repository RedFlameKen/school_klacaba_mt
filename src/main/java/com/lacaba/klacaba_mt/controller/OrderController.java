package com.lacaba.klacaba_mt.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lacaba.klacaba_mt.service.OrderService;

@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;
    
    @GetMapping("/order")
    public ResponseEntity<ArrayList<String>> orderMapping(){
        ArrayList<String> orders = orderService.listOrders();
        return ResponseEntity.ok(orders);
    }

}
