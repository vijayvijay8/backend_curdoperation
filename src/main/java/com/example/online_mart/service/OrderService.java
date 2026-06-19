package com.example.online_mart.service;

import com.example.online_mart.entity.Orders;

import java.util.List;

public interface OrderService {

    Orders saveproduct(Orders orders);

    List<Orders> viewallOrders();

    Orders updateorders(Long id,Orders orders);

    void deleteorders(Long id);
}
