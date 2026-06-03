package com.gmo.controller;


import com.gmo.service.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;
import com.gmo.pojo.Order;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RefreshScope
public class OrderController{

    @Autowired
    private IOrderService orderService;

    @Value("${server.port}")
    private String port;

    @GetMapping("/{id}")
    public Order queryById(@PathVariable Long id){
        return orderService.queryById(id) ;
    }

    @GetMapping("/port")
    public String getPort(){
        return "当前端口号" + port;
    }

    @GetMapping
    public List<Order> selectAll(){
        return orderService.selectAll();
    }

    @GetMapping("/create")
    public String create(){
        return orderService.create();
    }
}
