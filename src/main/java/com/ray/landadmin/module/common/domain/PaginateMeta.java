package com.ray.landadmin.module.common.domain;

import lombok.Data;

/**
 *
 * 分页元数据
 *
 * @author liuyi
 * 创建日期： 2025-08-15
 */
@Data
public class PaginateMeta {

    /**
     * 当前页数量
     */
    private Integer itemCount;

    /**
     * 总数量
     */
    private Long totalItems;

    /**
     * 每页数量
     */
    private Long perPage;

    /**
     * 总页数
     */
    private Long totalPages;

    /**
     * 当前页
     */
    private Long currentPage;
}
