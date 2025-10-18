package com.lacaba.klacaba_mt.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public ArrayList<String> listOrders(){
        ArrayList<String> orders = new ArrayList<>();
        orders.add(0,"Ballpen");
        orders.add(1,"Pencil");
        orders.add(2,"Notebook");
        return orders;
    }
    
}
