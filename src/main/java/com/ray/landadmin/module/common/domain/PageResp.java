package com.ray.landadmin.module.common.domain;

import lombok.Data;

import java.util.List;

/**
 *
 * 分页返回结果
 *
 * @author liuyi
 * 创建日期： 2025-08-15
 */
@Data
public class PageResp<T> {

    private PaginateMeta meta;

    private List<T> items;
}
