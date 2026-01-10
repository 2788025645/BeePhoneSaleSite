package com.littlebee.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.littlebee.entity.ShoppingForm;
import org.apache.ibatis.annotations.Mapper;

/**
 * 购物车数据访问接口
 */
@Mapper
public interface ShoppingFormMapper extends BaseMapper<ShoppingForm> {
}
