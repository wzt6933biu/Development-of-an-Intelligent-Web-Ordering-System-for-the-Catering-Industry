package com.sun5hine.bieyun.service.wxuser;

import com.sun5hine.bieyun.pojo.dto.WxLoginDTO;
import com.sun5hine.bieyun.pojo.entity.Wxuser;
import com.sun5hine.bieyun.pojo.vo.WxLoginVO;

public interface WxLoginService {
    WxLoginVO login(WxLoginDTO wxLoginDTO);

    Wxuser info();
}
