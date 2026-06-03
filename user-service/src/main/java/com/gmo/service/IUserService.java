package com.gmo.service;

import com.gmo.pojo.Result;
import com.gmo.pojo.User;

public interface IUserService {
    public User queryById(Long id);
}
