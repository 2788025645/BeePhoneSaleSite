package com.littlebee.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.littlebee.dto.OrderVO;
import com.littlebee.entity.OrderForm;
import com.littlebee.entity.ShoppingForm;
import com.littlebee.exception.BusinessException;
import com.littlebee.mapper.OrderFormMapper;
import com.littlebee.mapper.ShoppingFormMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 订单服务类
 */
@Service
public class OrderService {

    private final OrderFormMapper orderFormMapper;
    private final ShoppingFormMapper shoppingFormMapper;

    public OrderService(OrderFormMapper orderFormMapper, ShoppingFormMapper shoppingFormMapper) {
        this.orderFormMapper = orderFormMapper;
        this.shoppingFormMapper = shoppingFormMapper;
    }

    @Transactional
    public OrderVO createOrder(String logname) {
        QueryWrapper<ShoppingForm> cartWrapper = new QueryWrapper<>();
        cartWrapper.eq("logname", logname);
        List<ShoppingForm> cartItems = shoppingFormMapper.selectList(cartWrapper);
        
        if (cartItems.isEmpty()) {
            throw new BusinessException("购物车为空，无法创建订单");
        }

        String orderMess = buildOrderMessage(cartItems);
        OrderForm order = new OrderForm(logname, orderMess);
        orderFormMapper.insert(order);

        shoppingFormMapper.delete(cartWrapper);
        return convertToVO(order);
    }

    public List<OrderVO> getOrderList(String logname) {
        QueryWrapper<OrderForm> wrapper = new QueryWrapper<>();
        wrapper.eq("logname", logname);
        List<OrderForm> orders = orderFormMapper.selectList(wrapper);
        return orders.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    public OrderVO getOrderDetail(Integer orderNumber, String logname) {
        OrderForm order = orderFormMapper.selectById(orderNumber);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        if (!order.getLogname().equals(logname)) {
            throw new BusinessException("无权查看该订单");
        }
        return convertToVO(order);
    }

    private String buildOrderMessage(List<ShoppingForm> cartItems) {
        StringBuilder sb = new StringBuilder();
        float total = 0f;
        for (int i = 0; i < cartItems.size(); i++) {
            ShoppingForm item = cartItems.get(i);
            float subtotal = item.getGoodsPrice() * item.getGoodsAmount();
            total += subtotal;
            if (i > 0) sb.append("; ");
            sb.append(item.getGoodsName()).append(" x ").append(item.getGoodsAmount())
              .append(" @ ¥").append(String.format("%.2f", item.getGoodsPrice()))
              .append(" = ¥").append(String.format("%.2f", subtotal));
        }
        sb.append(" | 总计: ¥").append(String.format("%.2f", total));
        return sb.toString();
    }

    private OrderVO convertToVO(OrderForm order) {
        return new OrderVO(order.getOrderNumber(), order.getLogname(), order.getMess());
    }

    private OrderVO converTOVO(OrderForm order){
        return new OrderVO(order.getOrderNumber(),order.getLogname(),order.getMess());
    }
}
