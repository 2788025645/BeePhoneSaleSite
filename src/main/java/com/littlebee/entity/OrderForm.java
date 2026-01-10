package com.littlebee.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("order_form")
public class OrderForm {

    @TableId(value = "order_number", type = IdType.AUTO)
    private Integer orderNumber;

    @TableField("logname")
    private String logname;

    @TableField("mess")
    private String mess;

    public OrderForm() {}

    public OrderForm(String logname, String mess) {
        this.logname = logname;
        this.mess = mess;
    }

    public Integer getOrderNumber() { return orderNumber; }
    public void setOrderNumber(Integer orderNumber) { this.orderNumber = orderNumber; }
    public String getLogname() { return logname; }
    public void setLogname(String logname) { this.logname = logname; }
    public String getMess() { return mess; }
    public void setMess(String mess) { this.mess = mess; }
}
