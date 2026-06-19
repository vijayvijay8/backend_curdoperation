package com.example.online_mart.controller;

import com.example.online_mart.entity.Orders;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/Orders")
public interface OrdersController {

    @PostMapping("/saveorders")
    Orders saveproduct(@RequestBody Orders order);

    @GetMapping("/vieworders")
    List<Orders> viewallorders();

    @PutMapping("/update{id}")
    Orders updateorders(@PathVariable Long id,@RequestBody Orders order);

    @DeleteMapping("delete{id}")
    void deleteorders(@PathVariable Long id);
}
