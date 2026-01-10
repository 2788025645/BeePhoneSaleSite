package com.littlebee.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.littlebee.dto.LoginRequest;
import com.littlebee.dto.RegisterRequest;
import com.littlebee.entity.User;
import com.littlebee.exception.BusinessException;
import com.littlebee.mapper.UserMapper;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户服务类
 * 处理用户注册、登录、退出等业务逻辑
 */
@Service
public class UserService {

    private static final String SESSION_USER_KEY = "currentUser";

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * 用户注册
     */
    @Transactional
    public User register(RegisterRequest request) {
        if (request.getLogname() == null || request.getLogname().trim().isEmpty()) {
            throw new BusinessException("用户名不能为空");
        }
        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            throw new BusinessException("密码不能为空");
        }

        // 验证用户名唯一性
        if (userMapper.selectById(request.getLogname()) != null) {
            throw new BusinessException("用户名已被占用");
        }

        User user = new User();
        user.setLogname(request.getLogname());
        user.setPassword(request.getPassword());
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        user.setRealname(request.getRealname());

        userMapper.insert(user);
        return user;
    }

    /**
     * 用户登录
     */
    public User login(LoginRequest request, HttpSession session) {
        if (request.getLogname() == null || request.getLogname().trim().isEmpty()) {
            throw new BusinessException("用户名不能为空");
        }
        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            throw new BusinessException("密码不能为空");
        }

        User user = userMapper.selectById(request.getLogname());
        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }

        if (!user.getPassword().equals(request.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }

        session.setAttribute(SESSION_USER_KEY, user.getLogname());
        return user;
    }

    /**
     * 用户退出
     */
    public void logout(HttpSession session) {
        session.removeAttribute(SESSION_USER_KEY);
        session.invalidate();
    }

    /**
     * 获取当前登录用户
     */
    public User getCurrentUser(HttpSession session) {
        String logname = (String) session.getAttribute(SESSION_USER_KEY);
        if (logname == null) {
            return null;
        }
        return userMapper.selectById(logname);
    }

    /**
     * 检查用户是否已登录
     */
    public boolean isLoggedIn(HttpSession session) {
        return session.getAttribute(SESSION_USER_KEY) != null;
    }

    /**
     * 获取当前登录用户名
     */
    public String getCurrentLogname(HttpSession session) {
        return (String) session.getAttribute(SESSION_USER_KEY);
    }
}
