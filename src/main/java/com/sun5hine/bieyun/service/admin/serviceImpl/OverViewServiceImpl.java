package com.sun5hine.bieyun.service.admin.serviceImpl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sun5hine.bieyun.mapper.OverViewMapper;
import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Shops;
import com.sun5hine.bieyun.pojo.vo.OverviewVO;
import com.sun5hine.bieyun.service.admin.OverViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class OverViewServiceImpl implements OverViewService {

    @Autowired
    private OverViewMapper overViewMapper;

    @Override
    public OverviewVO overview(ListDTO listDTO) {
        OverviewVO overviewVO = new OverviewVO();
        
        // 获取商户数量
        overviewVO.setMerchantNumber(overViewMapper.getMerchantNumber());
        
        // 获取用户数量
        overviewVO.setUserNumber(overViewMapper.getUserNumber());
        
        // 获取订单数量
        overviewVO.setOrderNumber(overViewMapper.getOrderNumber());
        
        // 获取总金额
        overviewVO.setTotalMoney(overViewMapper.getTotalMoney());
        
        // 分页查询店铺列表
        PageHelper.startPage(listDTO.getPage(), listDTO.getPageSize());
        Page<Shops> shopPage = overViewMapper.getShopList(listDTO);
        
        // 设置分页数据和总数
        overviewVO.setTotal(shopPage.getTotal());
        overviewVO.setShopList(shopPage.getResult());
        
        return overviewVO;
    }
}
