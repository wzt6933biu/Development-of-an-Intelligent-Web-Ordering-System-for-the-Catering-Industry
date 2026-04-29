package com.sun5hine.bieyun.pojo.dto;

import com.sun5hine.bieyun.pojo.entity.WxAiContextData;
import lombok.Data;

@Data
public class WxAiChatDTO {
    private String message;
    private String context;
    private WxAiContextData data;
}
