package com.littlebee.controller;

import com.littlebee.dto.ApiResponse;
import com.littlebee.dto.LoginRequest;
import com.littlebee.dto.RegisterRequest;
import com.littlebee.entity.User;
import com.littlebee.exception.BusinessException;
import com.littlebee.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户控制器
 * 处理用户注册、登录、退出等API请求
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 用户注册接口
     * POST /api/user/register
     * @param request 注册请求
     * @return 注册结果
     */
    @PostMapping("/register")
    public ApiResponse<Map<String, Object>> register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.register(request);
        
        Map<String, Object> data = new HashMap<>();
        data.put("logname", user.getLogname());
        data.put("realname", user.getRealname());
        
        return ApiResponse.success("注册成功", data);
    }


    /**
     * 用户登录接口
     * POST /api/user/login
     * @param request 登录请求
     * @param session HTTP会话
     * @return 登录结果
     */
    @PostMapping("/login")
    public ApiResponse<Map<String, Object>> login(@Valid @RequestBody LoginRequest request, 
                                                   HttpSession session) {
        User user = userService.login(request, session);
        
        Map<String, Object> data = new HashMap<>();
        data.put("logname", user.getLogname());
        data.put("realname", user.getRealname());
        data.put("phone", user.getPhone());
        data.put("address", user.getAddress());
        
        return ApiResponse.success("登录成功", data);
    }

    /**
     * 用户退出接口
     * POST /api/user/logout
     * @param session HTTP会话
     * @return 退出结果
     */
    @PostMapping("/logout")
    public ApiResponse<Void> logout(HttpSession session) {
        userService.logout(session);
        return ApiResponse.success("退出成功", null);
    }

    /**
     * 获取当前用户信息接口
     * GET /api/user/info
     * @param session HTTP会话
     * @return 当前用户信息
     */
    @GetMapping("/info")
    public ApiResponse<Map<String, Object>> getCurrentUserInfo(HttpSession session) {
        User user = userService.getCurrentUser(session);
        
        if (user == null) {
            throw new BusinessException(401, "用户未登录");
        }
        
        Map<String, Object> data = new HashMap<>();
        data.put("logname", user.getLogname());
        data.put("realname", user.getRealname());
        data.put("phone", user.getPhone());
        data.put("address", user.getAddress());
        
        return ApiResponse.success(data);
    }
}
