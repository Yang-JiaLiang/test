package com.itheima.test.ApiTest;

import lombok.Data;

/**
 * API响应数据模型
 * @author YangJiaLiang
 * @create 2025/1/11
 */
@Data
public class ApiResponse {
    
    /**
     * 接口响应码
     */
    private String code;
    
    /**
     * 接口响应描述
     */
    private String msg;
    
    /**
     * 时间戳
     */
    private Long timestamp;
    
    /**
     * 接口返回值
     */
    private Object data;
    
    public ApiResponse() {
    }
    
    public ApiResponse(String code, String msg, Long timestamp, Object data) {
        this.code = code;
        this.msg = msg;
        this.timestamp = timestamp;
        this.data = data;
    }
}
