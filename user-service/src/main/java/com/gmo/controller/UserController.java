package com.gmo.controller;

import com.gmo.pojo.Result;
import com.gmo.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.gmo.pojo.User;

@RestController
@RequestMapping("/user")
@RefreshScope

public class UserController {

    @Autowired
    private IUserService userService;

    @Value("${server.port}")
    private String port;

    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        User user = userService.queryById(id);
        return Result.success(user);
    }

    @GetMapping("/port")
    public String getPort(){
        return "当前端口号" + port;
    }
}
