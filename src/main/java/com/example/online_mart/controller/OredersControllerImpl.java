package com.example.online_mart.controller;


import com.example.online_mart.entity.Orders;
import com.example.online_mart.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class OredersControllerImpl implements OrdersController {

    private final OrderService orderService;

    @Override
    public Orders saveproduct(Orders orders)
    {
        return orderService.saveproduct(orders);
    }

    @Override
    public List<Orders> viewallorders()
    {
        return orderService.viewallOrders();
    }

    @Override
    public Orders updateorders(Long id,Orders orders)
    {
        return orderService.updateorders(id,orders);
    }

    @Override
    public void deleteorders(Long id)
    {
        orderService.deleteorders(id);
    }
}
