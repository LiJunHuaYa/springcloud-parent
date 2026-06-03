package com.gmo.mapper;


import org.apache.ibatis.annotations.Mapper;
import com.gmo.pojo.Order;

import java.util.List;

/**
 * 订单管理持久层接口
 */
@Mapper
public interface OrderMapper {
    /**
     * 根据id查询
     * @param id
     * @return
     */
    Order queryById(Long id);

    List<Order> selectAll();
}