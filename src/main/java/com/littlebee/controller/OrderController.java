package com.littlebee.controller;

import com.littlebee.dto.ApiResponse;
import com.littlebee.dto.OrderVO;
import com.littlebee.exception.BusinessException;
import com.littlebee.service.OrderService;
import com.littlebee.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单控制器
 * 处理订单相关的API请求
 */
@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;

    public OrderController(OrderService orderService, UserService userService) {
        this.orderService = orderService;
        this.userService = userService;
    }

    /**
     * 获取当前登录用户名，未登录则抛出异常
     * @param session HTTP会话
     * @return 当前登录用户名
     * @throws BusinessException 用户未登录时抛出
     */
    private String requireLogin(HttpSession session) {
        String logname = userService.getCurrentLogname(session);
        if (logname == null) {
            throw new BusinessException(401, "请先登录");
        }
        return logname;
    }

    /**
     * 创建订单
     * POST /api/order/create
     * @param session HTTP会话
     * @return 创建的订单
     */
    @PostMapping("/create")
    public ApiResponse<OrderVO> createOrder(HttpSession session) {
        String logname = requireLogin(session);
        OrderVO order = orderService.createOrder(logname);
        return ApiResponse.success("订单创建成功", order);
    }

    /**
     * 获取订单列表
     * GET /api/order/list
     * @param session HTTP会话
     * @return 订单列表
     */
    @GetMapping("/list")
    public ApiResponse<List<OrderVO>> getOrderList(HttpSession session) {
        String logname = requireLogin(session);
        List<OrderVO> orders = orderService.getOrderList(logname);
        return ApiResponse.success(orders);
    }

    /**
     * 获取订单详情
     * GET /api/order/{orderNumber}
     * @param orderNumber 订单流水号
     * @param session HTTP会话
     * @return 订单详情
     */
    @GetMapping("/{orderNumber}")
    public ApiResponse<OrderVO> getOrderDetail(@PathVariable Integer orderNumber,
                                                HttpSession session) {
        String logname = requireLogin(session);
        OrderVO order = orderService.getOrderDetail(orderNumber, logname);
        return ApiResponse.success(order);
    }
}
