package com.sun5hine.bieyun.service.wxuser;

import com.sun5hine.bieyun.pojo.dto.WxOrderDTO;
import com.sun5hine.bieyun.pojo.vo.WxOrderListVO;

import java.util.List;

public interface WxOrderService {
    void create(WxOrderDTO wxOrderDTO);

    List<WxOrderListVO> list(Long merchantId);

    void cancel(Integer orderId);
}
