package com.littlebee.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("shopping_form")
public class ShoppingForm {

    @TableField("goods_id")
    private String goodsId;

    @TableField("logname")
    private String logname;

    @TableField("goods_name")
    private String goodsName;

    @TableField("goods_price")
    private Float goodsPrice;

    @TableField("goods_amount")
    private Integer goodsAmount;

    public ShoppingForm() {}

    public ShoppingForm(String goodsId, String logname, String goodsName, Float goodsPrice, Integer goodsAmount) {
        this.goodsId = goodsId;
        this.logname = logname;
        this.goodsName = goodsName;
        this.goodsPrice = goodsPrice;
        this.goodsAmount = goodsAmount;
    }

    public String getGoodsId() { return goodsId; }
    public void setGoodsId(String goodsId) { this.goodsId = goodsId; }
    public String getLogname() { return logname; }
    public void setLogname(String logname) { this.logname = logname; }
    public String getGoodsName() { return goodsName; }
    public void setGoodsName(String goodsName) { this.goodsName = goodsName; }
    public Float getGoodsPrice() { return goodsPrice; }
    public void setGoodsPrice(Float goodsPrice) { this.goodsPrice = goodsPrice; }
    public Integer getGoodsAmount() { return goodsAmount; }
    public void setGoodsAmount(Integer goodsAmount) { this.goodsAmount = goodsAmount; }
}
