package com.sun5hine.bieyun.pojo.dto;

import lombok.Data;

@Data
public class StatisticsQueryDTO {

    /**
     * 页码，默认1
     */
    private Integer page = 1;

    /**
     * 每页大小，默认10
     */
    private Integer pageSize = 10;

    /**
     * 排序字段
     */
    private String sortField;

    /**
     * 排序方式（ASC/DESC）
     */
    private String sortOrder;

    /**
     * 搜索关键字
     */
    private String key;
}
