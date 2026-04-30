package com.sun5hine.bieyun.service.wxuser;

import com.sun5hine.bieyun.pojo.dto.WxAiChatDTO;
import com.sun5hine.bieyun.pojo.vo.AiChatVO;

public interface WxAiService {

    /**
     * AI点餐助手对话
     * @param chatDTO 对话请求
     * @return AI响应
     */
    AiChatVO chat(WxAiChatDTO chatDTO);
}
