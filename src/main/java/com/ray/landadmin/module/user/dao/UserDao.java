package com.ray.landadmin.module.user.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ray.landadmin.module.user.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 *
 *
 * @author liuyi
 * 创建日期： 2025-08-15
 */
@Mapper
public interface UserDao extends BaseMapper<UserEntity> {
    List<UserEntity> selectUser();
}
