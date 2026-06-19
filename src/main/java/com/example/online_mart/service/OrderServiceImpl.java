package com.example.online_mart.service;


import com.example.online_mart.entity.Orders;
import com.example.online_mart.repository.OrdersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrdersRepository ordersRepository;

    @Override
    public Orders saveproduct(Orders orders)
    {
       return ordersRepository.save(orders);
    }

    @Override
    public List<Orders> viewallOrders()
    {
        return ordersRepository.findAll();
    }

    @Override
    public Orders updateorders(Long id,Orders orders)
    {
        Optional<Orders> or = ordersRepository.findById(id);
        or.get().setAddress(orders.getAddress());
        or.get().setOrder_status(orders.getOrder_status());
        or.get().setDaytoRecive(orders.getDaytoRecive());
        or.get().setPayment_status(orders.getPayment_status());
        return ordersRepository.save(or.get());
    }
    @Override
    public void deleteorders(Long id)
    {
        Optional<Orders> order = ordersRepository.findById(id);
         ordersRepository.deleteById(id);
    }
}
