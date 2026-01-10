package com.littlebee.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.littlebee.dto.MobileVO;
import com.littlebee.entity.MobileClassify;
import com.littlebee.entity.MobileForm;
import com.littlebee.exception.BusinessException;
import com.littlebee.mapper.MobileClassifyMapper;
import com.littlebee.mapper.MobileFormMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MobileService {

    private final MobileFormMapper mobileFormMapper;
    private final MobileClassifyMapper mobileClassifyMapper;

    public MobileService(MobileFormMapper mobileFormMapper, MobileClassifyMapper mobileClassifyMapper) {
        this.mobileFormMapper = mobileFormMapper;
        this.mobileClassifyMapper = mobileClassifyMapper;
    }

    public List<MobileVO> getAllMobiles() {
        List<MobileForm> mobiles = mobileFormMapper.selectList(null);
        return mobiles.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    public List<MobileVO> getMobilesByClassify(Integer classifyId) {
        QueryWrapper<MobileForm> wrapper = new QueryWrapper<>();
        wrapper.eq("id", classifyId);
        List<MobileForm> mobiles = mobileFormMapper.selectList(wrapper);
        return mobiles.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    public MobileVO getMobileByVersion(String version) {
        MobileForm mobile = mobileFormMapper.selectById(version);
        if (mobile == null) {
            throw new BusinessException("手机不存在");
        }
        return convertToVO(mobile);
    }

    public List<MobileVO> searchMobiles(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllMobiles();
        }
        QueryWrapper<MobileForm> wrapper = new QueryWrapper<>();
        wrapper.like("mobile_name", keyword.trim()).or().like("mobile_version", keyword.trim());
        List<MobileForm> mobiles = mobileFormMapper.selectList(wrapper);
        return mobiles.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    private MobileVO convertToVO(MobileForm mobile) {
        MobileVO vo = new MobileVO();
        vo.setMobileVersion(mobile.getMobileVersion());
        vo.setMobileName(mobile.getMobileName());
        vo.setMobileMade(mobile.getMobileMade());
        vo.setMobilePrice(mobile.getMobilePrice());
        vo.setMobileMess(mobile.getMobileMess());
        vo.setMobilePic(mobile.getMobilePic());
        if (mobile.getClassifyId() != null) {
            vo.setClassifyId(mobile.getClassifyId());
            MobileClassify classify = mobileClassifyMapper.selectById(mobile.getClassifyId());
            if (classify != null) {
                vo.setClassifyName(classify.getName());
            }
        }
        return vo;
    }
}
