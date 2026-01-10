package com.littlebee.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * 用户注册请求DTO
 */
public class RegisterRequest {

    @NotBlank(message = "用户名不能为空")
    private String logname;

    @NotBlank(message = "密码不能为空")
    private String password;

    private String phone;

    private String address;

    private String realname;

    public RegisterRequest() {
    }

    public RegisterRequest(String logname, String password, String phone, 
                          String address, String realname) {
        this.logname = logname;
        this.password = password;
        this.phone = phone;
        this.address = address;
        this.realname = realname;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRealname() {
        return realname;
    }

    public void setRealname(String realname) {
        this.realname = realname;
    }
}
