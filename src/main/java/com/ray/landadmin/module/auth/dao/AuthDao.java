package com.ray.landadmin.module.auth.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ray.landadmin.module.auth.entity.RbacPermissionEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 *
 *
 * @author liuyi
 * 创建日期： 2025-08-15
 */
@Mapper
public interface AuthDao extends BaseMapper<RbacPermissionEntity> {
}
