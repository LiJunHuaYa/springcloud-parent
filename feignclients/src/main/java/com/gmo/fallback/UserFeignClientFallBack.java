package com.gmo.fallback;

import com.gmo.feigclients.UserFeignClient;
import com.gmo.pojo.Result;
import com.gmo.pojo.User;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserFeignClientFallBack implements FallbackFactory<UserFeignClient> {

    @Override
    public UserFeignClient create(Throwable cause) {
        cause.printStackTrace();
        System.out.println("UserFeignClient降级处理~~~~~·");
        return new UserFeignClient(){
            @Override
            public Result<User> getUserById(Long id) {
                User user = new User();
                user.setUsername("服务降级了...");
                return Result.failure(user);
            }
        };
    }
}
