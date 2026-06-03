package com.gmo.mapper;

import com.gmo.pojo.Result;
import com.gmo.pojo.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    User queryById(Long id);
}
