package com.littlebee.controller;

import com.littlebee.dto.ApiResponse;
import com.littlebee.entity.MobileClassify;
import com.littlebee.service.MobileClassifyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 手机分类控制器
 * 处理手机分类相关API请求
 */
@RestController
@RequestMapping("/api/classify")
public class MobileClassifyController {

    private final MobileClassifyService mobileClassifyService;

    public MobileClassifyController(MobileClassifyService mobileClassifyService) {
        this.mobileClassifyService = mobileClassifyService;
    }

    /**
     * 获取所有分类
     * GET /api/classify/list
     * @return 所有手机分类列表
     */
    @GetMapping("/list")
    public ApiResponse<List<MobileClassify>> getAllClassify() {
        List<MobileClassify> classifyList = mobileClassifyService.getAllClassify();
        return ApiResponse.success(classifyList);
    }

    /**
     * 获取指定分类
     * GET /api/classify/{id}
     * @param id 分类ID
     * @return 指定的手机分类
     */
    @GetMapping("/{id}")
    public ApiResponse<MobileClassify> getClassifyById(@PathVariable Integer id) {
        MobileClassify classify = mobileClassifyService.getClassifyById(id);
        return ApiResponse.success(classify);
    }
}
