package com.littlebee.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.littlebee.dto.AddCartRequest;
import com.littlebee.dto.CartItemVO;
import com.littlebee.dto.UpdateCartRequest;
import com.littlebee.entity.ShoppingForm;
import com.littlebee.exception.BusinessException;
import com.littlebee.mapper.ShoppingFormMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShoppingCartService {

    private final ShoppingFormMapper shoppingFormMapper;

    public ShoppingCartService(ShoppingFormMapper shoppingFormMapper) {
        this.shoppingFormMapper = shoppingFormMapper;
    }

    @Transactional
    public List<CartItemVO> getCartItems(String logname) {
        QueryWrapper<ShoppingForm> wrapper = new QueryWrapper<>();
        wrapper.eq("logname", logname);
        List<ShoppingForm> items = shoppingFormMapper.selectList(wrapper);
        return items.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Transactional
    public CartItemVO addToCart(String logname, AddCartRequest request) {  // 实际是上一层的东西
        QueryWrapper<ShoppingForm> wrapper = new QueryWrapper<>();
        wrapper.eq("goods_id", request.getGoodsId()).eq("logname", logname);
        ShoppingForm existing = shoppingFormMapper.selectOne(wrapper);

        ShoppingForm item;
        if (existing != null) {
            existing.setGoodsAmount(existing.getGoodsAmount() + request.getGoodsAmount());
            shoppingFormMapper.update(existing, wrapper);
            item = existing;
        } else {
            item = new ShoppingForm(request.getGoodsId(), logname, request.getGoodsName(),
                    request.getGoodsPrice(), request.getGoodsAmount());
            shoppingFormMapper.insert(item);
        }
        return convertToVO(item);
    }

    @Transactional
    public CartItemVO updateCartItem(String logname, UpdateCartRequest request) {
        QueryWrapper<ShoppingForm> wrapper = new QueryWrapper<>();
        wrapper.eq("goods_id", request.getGoodsId()).eq("logname", logname);
        ShoppingForm item = shoppingFormMapper.selectOne(wrapper);
        if (item == null) {
            throw new BusinessException("购物车中不存在该商品");
        }
        item.setGoodsAmount(request.getGoodsAmount());
        shoppingFormMapper.update(item, wrapper);
        return convertToVO(item);
    }

    @Transactional
    public void removeFromCart(String logname, String goodsId) {
        QueryWrapper<ShoppingForm> wrapper = new QueryWrapper<>();
        wrapper.eq("goods_id", goodsId).eq("logname", logname);
        int deleted = shoppingFormMapper.delete(wrapper);
        if (deleted == 0) {
            throw new BusinessException("购物车中不存在该商品");
        }
    }

    @Transactional
    public void clearCart(String logname) {
        QueryWrapper<ShoppingForm> wrapper = new QueryWrapper<>();
        wrapper.eq("logname", logname);
        shoppingFormMapper.delete(wrapper);
    }

    public Float calculateTotal(String logname) {
        QueryWrapper<ShoppingForm> wrapper = new QueryWrapper<>();
        wrapper.eq("logname", logname);
        List<ShoppingForm> items = shoppingFormMapper.selectList(wrapper);
        return items.stream()
                .filter(i -> i.getGoodsPrice() != null && i.getGoodsAmount() != null)
                .map(i -> i.getGoodsPrice() * i.getGoodsAmount())
                .reduce(0f, Float::sum);
    }

    public List<ShoppingForm> getCartItemEntities(String logname) {
        QueryWrapper<ShoppingForm> wrapper = new QueryWrapper<>();
        wrapper.eq("logname", logname);
        return shoppingFormMapper.selectList(wrapper);
    }

    private CartItemVO convertToVO(ShoppingForm item) {
        return new CartItemVO(item.getGoodsId(), item.getGoodsName(), item.getGoodsPrice(), item.getGoodsAmount());
    }
}
