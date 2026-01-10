package com.littlebee.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * 用户登录请求DTO
 */
public class LoginRequest {

    @NotBlank(message = "用户名不能为空")
    private String logname;

    @NotBlank(message = "密码不能为空")
    private String password;

    public LoginRequest() {
    }

    public LoginRequest(String logname, String password) {
        this.logname = logname;
        this.password = password;
    }

    public String getLogname() {
        return logname;
    }

    public void setLogname(String logname) {
        this.logname = logname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
