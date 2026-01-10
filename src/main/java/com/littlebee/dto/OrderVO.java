package com.littlebee.dto;

/**
 * 订单响应VO
 */
public class OrderVO {

    private Integer orderNumber;
    private String logname;
    private String mess;

    public OrderVO() {
    }

    public OrderVO(Integer orderNumber, String logname, String mess) {
        this.orderNumber = orderNumber;
        this.logname = logname;
        this.mess = mess;
    }

    public Integer getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(Integer orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getLogname() {
        return logname;
    }

    public void setLogname(String logname) {
        this.logname = logname;
    }

    public String getMess() {
        return mess;
    }

    public void setMess(String mess) {
        this.mess = mess;
    }
}
