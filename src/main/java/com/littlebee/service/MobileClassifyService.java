package com.littlebee.service;

import com.littlebee.entity.MobileClassify;
import com.littlebee.exception.BusinessException;
import com.littlebee.mapper.MobileClassifyMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 手机分类服务类
 */
@Service
public class MobileClassifyService {

    private final MobileClassifyMapper mobileClassifyMapper;

    public MobileClassifyService(MobileClassifyMapper mobileClassifyMapper) {
        this.mobileClassifyMapper = mobileClassifyMapper;
    }

    /**
     * 获取所有分类
     */
    public List<MobileClassify> getAllClassify() {
        return mobileClassifyMapper.selectList(null);
    }

    /**
     * 获取指定分类
     */
    public MobileClassify getClassifyById(Integer id) {
        MobileClassify classify = mobileClassifyMapper.selectById(id);
        if (classify == null) {
            throw new BusinessException("分类不存在");
        }
        return classify;
    }
}
