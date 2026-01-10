package com.littlebee.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.NotBlank;

/**
 * 用户实体类
 * 用户名(logname)作为主键
 */
@TableName("user")
public class User {

    @TableId("logname")
    @NotBlank(message = "用户名不能为空")
    private String logname;

    @TableField("password")
    @NotBlank(message = "密码不能为空")
    private String password;

    @TableField("phone")
    private String phone;

    @TableField("address")
    private String address;

    @TableField("realname")
    private String realname;

    public User() {
    }

    public User(String logname, String password, String phone, String address, String realname) {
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
