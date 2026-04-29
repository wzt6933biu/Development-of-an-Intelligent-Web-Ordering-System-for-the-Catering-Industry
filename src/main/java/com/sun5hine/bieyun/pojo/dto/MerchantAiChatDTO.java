package com.sun5hine.bieyun.pojo.dto;

import com.sun5hine.bieyun.pojo.entity.MerchantAiContextData;
import lombok.Data;

@Data
public class MerchantAiChatDTO {
    private String message;
    private String context;
    private MerchantAiContextData data;
}