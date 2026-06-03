package com.gmo.service;

import com.gmo.pojo.Order;

import java.util.List;

public interface IOrderService {

    Order queryById(Long id);

    List<Order> selectAll();

    String create();
}
