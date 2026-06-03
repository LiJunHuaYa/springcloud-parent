package com.gmo.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 专门给前端返回数据的实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private Boolean success; // 是否成功
    private String message; // 返回操作信息
    private T data; // 返回数据

    // 成功的静态方法
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>(true,"操作成功",data);
        return result;
    }

    // 失败的静态方法
    public static <T> Result<T> failure(String message) {
        Result<T> result = new Result<>(false,message,null);
        return result;
    }

    // 失败的静态方法
    public static <T> Result<T> failure(T data) {
        Result<T> result = new Result<>(true,"操作失败",data);
        return result;
    }
}