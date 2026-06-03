package com.gmo.feigclients;

import com.gmo.fallback.UserFeignClientFallBack;
import com.gmo.pojo.Result;
import com.gmo.pojo.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//指定当前这个FeignClient是调用哪个服务
@FeignClient(value = "user-service",fallbackFactory = UserFeignClientFallBack.class)
public interface UserFeignClient {

     @GetMapping("/user/{id}")
     Result<User> getUserById(@PathVariable Long id);
}
