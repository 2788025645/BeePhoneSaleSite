package com.littlebee.controller;

import com.littlebee.dto.ApiResponse;
import com.littlebee.dto.MobileVO;
import com.littlebee.service.MobileService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 手机产品控制器
 * 处理手机产品相关API请求
 */
@RestController
@RequestMapping("/api/mobile")
public class MobileController {

    private final MobileService mobileService;

    public MobileController(MobileService mobileService) {
        this.mobileService = mobileService;
    }

    /**
     * 获取所有手机列表
     * GET /api/mobile/list
     * @return 所有手机产品列表
     */
    @GetMapping("/list")
    public ApiResponse<List<MobileVO>> getAllMobiles() {
        List<MobileVO> mobiles = mobileService.getAllMobiles();
        return ApiResponse.success(mobiles);
    }

    /**
     * 按分类获取手机列表
     * GET /api/mobile/list/{classifyId}
     * @param classifyId 分类ID
     * @return 该分类下的手机产品列表
     */
    @GetMapping("/list/{classifyId}")
    public ApiResponse<List<MobileVO>> getMobilesByClassify(@PathVariable Integer classifyId) {
        List<MobileVO> mobiles = mobileService.getMobilesByClassify(classifyId);
        return ApiResponse.success(mobiles);
    }


    /**
     * 获取手机详情
     * GET /api/mobile/{version}
     * @param version 手机版本/型号
     * @return 手机详情
     */
    @GetMapping("/{version}")
    public ApiResponse<MobileVO> getMobileByVersion(@PathVariable String version) {
        MobileVO mobile = mobileService.getMobileByVersion(version);
        return ApiResponse.success(mobile);
    }

    /**
     * 搜索手机
     * GET /api/mobile/search
     * @param keyword 搜索关键词
     * @return 匹配的手机产品列表
     */
    @GetMapping("/search")
    public ApiResponse<List<MobileVO>> searchMobiles(@RequestParam(required = false) String keyword) {
        List<MobileVO> mobiles = mobileService.searchMobiles(keyword);
        return ApiResponse.success(mobiles);
    }
}
