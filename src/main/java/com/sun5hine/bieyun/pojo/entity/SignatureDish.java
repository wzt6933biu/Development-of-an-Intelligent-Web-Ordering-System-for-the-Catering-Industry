package com.sun5hine.bieyun.pojo.entity;

import lombok.Data;
import java.util.List;

@Data
public class SignatureDish {
    private Integer id;
    private String name;
    private Double price;
    private Integer sales;
    private Double rating;
    private List<String> tags;
}
