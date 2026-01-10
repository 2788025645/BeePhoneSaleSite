package com.littlebee.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.littlebee.entity.MobileClassify;
import org.apache.ibatis.annotations.Mapper;

/**
 * 手机分类数据访问接口
 */
@Mapper
public interface MobileClassifyMapper extends BaseMapper<MobileClassify> {
}
