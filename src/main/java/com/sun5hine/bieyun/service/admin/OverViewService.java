package com.sun5hine.bieyun.service.admin;

import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.vo.OverviewVO;

public interface OverViewService {
    OverviewVO overview(ListDTO listDTO);
}
