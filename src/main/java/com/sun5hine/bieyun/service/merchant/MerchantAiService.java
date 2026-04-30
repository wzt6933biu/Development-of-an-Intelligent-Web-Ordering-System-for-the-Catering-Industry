package com.sun5hine.bieyun.service.merchant;

import com.sun5hine.bieyun.pojo.dto.MerchantAiChatDTO;
import com.sun5hine.bieyun.pojo.vo.AiChatVO;

public interface MerchantAiService {

    /**
     * AI智能对话
     * @param chatDTO 对话请求
     * @return AI响应
     */
    AiChatVO chat(MerchantAiChatDTO chatDTO);
}
