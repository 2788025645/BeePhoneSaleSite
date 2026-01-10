package com.littlebee.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.littlebee.entity.MobileForm;
import org.apache.ibatis.annotations.Mapper;

/**
 * 手机详情数据访问接口
 */
@Mapper
public interface MobileFormMapper extends BaseMapper<MobileForm> {
}
