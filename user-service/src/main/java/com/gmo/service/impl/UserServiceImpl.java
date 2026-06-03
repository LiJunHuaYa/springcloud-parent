package com.gmo.service.impl;

import com.gmo.mapper.UserMapper;
import com.gmo.pojo.Result;
import com.gmo.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.gmo.pojo.User;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Value("${server.port}")
    private String port;

    @Override
    public User queryById(Long id) {
        User user = userMapper.queryById(id);
        user.setPort("端口号：" + port);
        return user;
    }
}
