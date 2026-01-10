package com.littlebee.controller;

import com.littlebee.dto.AddCartRequest;
import com.littlebee.dto.ApiResponse;
import com.littlebee.dto.CartItemVO;
import com.littlebee.dto.UpdateCartRequest;
import com.littlebee.exception.BusinessException;
import com.littlebee.service.ShoppingCartService;
import com.littlebee.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 购物车控制器
 * 处理购物车相关的API请求
 */
@RestController
@RequestMapping("/api/cart")
public class ShoppingCartController {

    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    public ShoppingCartController(ShoppingCartService shoppingCartService, 
                                   UserService userService) {
        this.shoppingCartService = shoppingCartService;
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
     * 获取购物车列表
     * GET /api/cart/list
     * @param session HTTP会话
     * @return 购物车列表和总价
     */
    @GetMapping("/list")
    public ApiResponse<Map<String, Object>> getCartList(HttpSession session) {
        String logname = requireLogin(session);

        List<CartItemVO> items = shoppingCartService.getCartItems(logname);
        Float total = shoppingCartService.calculateTotal(logname);

        Map<String, Object> data = new HashMap<>();
        data.put("items", items);
        data.put("total", total);

        return ApiResponse.success(data);
    }

    /**
     * 添加商品到购物车
     * POST /api/cart/add
     * @param request 添加购物车请求
     * @param session HTTP会话
     * @return 添加结果
     */
    @PostMapping("/add")
    public ApiResponse<CartItemVO> addToCart(@Valid @RequestBody AddCartRequest request,
                                              HttpSession session) {
        String logname = requireLogin(session);
        CartItemVO item = shoppingCartService.addToCart(logname, request);
        return ApiResponse.success("添加成功", item);
    }

    /**
     * 更新购物车商品数量
     * PUT /api/cart/update
     * @param request 更新购物车请求
     * @param session HTTP会话
     * @return 更新结果
     */
    @PutMapping("/update")
    public ApiResponse<CartItemVO> updateCartItem(@Valid @RequestBody UpdateCartRequest request,
                                                   HttpSession session) {
        String logname = requireLogin(session);
        CartItemVO item = shoppingCartService.updateCartItem(logname, request);
        return ApiResponse.success("更新成功", item);
    }

    /**
     * 删除购物车商品
     * DELETE /api/cart/delete/{goodsId}
     * @param goodsId 商品ID
     * @param session HTTP会话
     * @return 删除结果
     */
    @DeleteMapping("/delete/{goodsId}")
    public ApiResponse<Void> removeFromCart(@PathVariable String goodsId,
                                             HttpSession session) {
        String logname = requireLogin(session);
        shoppingCartService.removeFromCart(logname, goodsId);
        return ApiResponse.success("删除成功", null);
    }

    /**
     * 清空购物车
     * DELETE /api/cart/clear
     * @param session HTTP会话
     * @return 清空结果
     */
    @DeleteMapping("/clear")
    public ApiResponse<Void> clearCart(HttpSession session) {
        String logname = requireLogin(session);
        shoppingCartService.clearCart(logname);
        return ApiResponse.success("购物车已清空", null);
    }
}
