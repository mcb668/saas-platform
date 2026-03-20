package com.saas.platform.dto;

import lombok.Data;

/**
 * 通用API响应DTO
 */
@Data
public class ApiResponse<T> {

    /** 错误编码（成功为0） */
    private Integer code;

    /** 错误信息 */
    private String msg;

    /** 响应数据 */
    private T data;

    public static <T> ApiResponse<T> success(T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(0);
        response.setMsg("success");
        response.setData(data);
        return response;
    }

    public static <T> ApiResponse<T> error(Integer code, String msg) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(code);
        response.setMsg(msg);
        return response;
    }
}
