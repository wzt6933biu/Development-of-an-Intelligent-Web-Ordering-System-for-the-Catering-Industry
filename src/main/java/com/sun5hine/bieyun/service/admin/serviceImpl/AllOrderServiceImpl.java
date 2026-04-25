package com.sun5hine.bieyun.service.admin.serviceImpl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sun5hine.bieyun.mapper.AllOrderMapper;
import com.sun5hine.bieyun.pojo.dto.ListDTO;
import com.sun5hine.bieyun.pojo.entity.Order;
import com.sun5hine.bieyun.pojo.vo.AllOrderListVO;
import com.sun5hine.bieyun.pojo.vo.OrderListVO;
import com.sun5hine.bieyun.pojo.vo.PageVO;
import com.sun5hine.bieyun.service.admin.AllOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AllOrderServiceImpl implements AllOrderService {
    @Autowired
    private AllOrderMapper allOrderMapper;

    @Override
    public PageVO<AllOrderListVO> list(ListDTO listDTO) {
        PageHelper.startPage(listDTO.getPage(), listDTO.getPageSize());
        List<AllOrderListVO> queryResult = allOrderMapper.list(listDTO);

        Map<Integer, AllOrderListVO> orderMap = new LinkedHashMap<>();
        for (AllOrderListVO vo : queryResult) {
            Integer orderId = vo.getId();
            if (!orderMap.containsKey(orderId)) {
                if (vo.getItems() == null) {
                    vo.setItems(new ArrayList<>());
                }
                orderMap.put(orderId, vo);
            } else {
                if (vo.getItems() != null && !vo.getItems().isEmpty()) {
                    orderMap.get(orderId).getItems().addAll(vo.getItems());
                }
            }
        }

        List<AllOrderListVO> mergedList = new ArrayList<>(orderMap.values());
        long total = ((Page<?>) queryResult).getTotal();

        return new PageVO<>(total, mergedList);
    }

    @Override
    public void update(Order order) {
        order.setUpdateTime(LocalDateTime.now());
        allOrderMapper.update(order);
    }
}
