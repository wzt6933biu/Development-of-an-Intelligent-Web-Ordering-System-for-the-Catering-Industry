package com.sun5hine.bieyun.pojo.dto;

import lombok.Data;

@Data
public class ListDTO {
    private Integer merchantId;
    private Integer page=1;
    private Integer pageSize=10;
    private String key;
    private String sortField;
    private String sortOrder;
}
