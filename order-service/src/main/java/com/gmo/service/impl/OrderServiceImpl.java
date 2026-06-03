package com.gmo.service.impl;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.gmo.feigclients.UserFeignClient;
import com.gmo.mapper.OrderMapper;
import com.gmo.pojo.Result;
import com.gmo.pojo.User;
import com.gmo.service.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gmo.pojo.Order;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class OrderServiceImpl implements IOrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private UserFeignClient userFeignClient;


    @Override
    @SentinelResource("Order#queryById")
    public Order queryById(Long id) {
        Order order = orderMapper.queryById(id);
        /*
        * RestTemplate 远程调用user服务获取user信息
        * String url,请求地址
        * HttpMethod method, 请求方式
        * @Nullable HttpEntity<?> requestEntity,设置请求头
        * Class<T> responseType ，返回值类型
        * Map<String,?> uriVariables 请求参数
        *
        * */
        //ResponseEntity<Result<User>> exchange = restTemplate.exchange("http://user-service:8081/user/" + order.getUserId(),
        //        HttpMethod.GET,
        //        null,
        //        new ParameterizedTypeReference<Result<User>>() {
        //        });
        //Result<User> result = exchange.getBody();

        /*
        * 通过userFeignClient上面的FeignClient("user-service")注解里面的内容 就知道你要调用哪个服务http://user-service
        * 通过getUserId方法上面的@GetMapping("/user/{id}")注解就知道你要调用的url路径 http://user-service/user/101
        *
        * */
        Result<User> result = userFeignClient.getUserById(order.getUserId());
        User user = result.getData();
        order.setUser(user);
        return order;
    }

    @Override
    @SentinelResource(value = "Order#selectAll")
    public List<Order> selectAll() {
        return orderMapper.selectAll();
    }

    @Override
    @SentinelResource("Order#create")
    public String create() {
        return "下单成功";
    }
}
