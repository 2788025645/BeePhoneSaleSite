package com.littlebee.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 更新购物车请求DTO
 */
public class UpdateCartRequest {

    @NotBlank(message = "商品ID不能为空")
    private String goodsId;

    @NotNull(message = "商品数量不能为空")
    @Min(value = 1, message = "商品数量至少为1")
    private Integer goodsAmount;

    public UpdateCartRequest() {
    }

    public UpdateCartRequest(String goodsId, Integer goodsAmount) {
        this.goodsId = goodsId;
        this.goodsAmount = goodsAmount;
    }

    public String getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(String goodsId) {
        this.goodsId = goodsId;
    }

    public Integer getGoodsAmount() {
        return goodsAmount;
    }

    public void setGoodsAmount(Integer goodsAmount) {
        this.goodsAmount = goodsAmount;
    }
}
