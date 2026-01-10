package com.littlebee.dto;

import java.util.Objects;

/**
 * 购物车项响应VO
 */
public class CartItemVO {

    private String goodsId;
    private String goodsName;
    private Float goodsPrice;
    private Integer goodsAmount;
    private Float subtotal;

    public CartItemVO() {
    }

    public CartItemVO(String goodsId, String goodsName, Float goodsPrice, Integer goodsAmount) {
        this.goodsId = goodsId;
        this.goodsName = goodsName;
        this.goodsPrice = goodsPrice;
        this.goodsAmount = goodsAmount;
        this.subtotal = (goodsPrice != null && goodsAmount != null) 
                        ? goodsPrice * goodsAmount : 0f;
    }

    public String getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(String goodsId) {
        this.goodsId = goodsId;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public Float getGoodsPrice() {
        return goodsPrice;
    }

    public void setGoodsPrice(Float goodsPrice) {
        this.goodsPrice = goodsPrice;
        updateSubtotal();
    }

    public Integer getGoodsAmount() {
        return goodsAmount;
    }

    public void setGoodsAmount(Integer goodsAmount) {
        this.goodsAmount = goodsAmount;
        updateSubtotal();
    }

    public Float getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Float subtotal) {
        this.subtotal = subtotal;
    }

    private void updateSubtotal() {
        this.subtotal = (goodsPrice != null && goodsAmount != null) 
                        ? goodsPrice * goodsAmount : 0f;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CartItemVO that = (CartItemVO) o;
        return Objects.equals(goodsId, that.goodsId) &&
               Objects.equals(goodsName, that.goodsName) &&
               Objects.equals(goodsPrice, that.goodsPrice) &&
               Objects.equals(goodsAmount, that.goodsAmount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(goodsId, goodsName, goodsPrice, goodsAmount);
    }
}
