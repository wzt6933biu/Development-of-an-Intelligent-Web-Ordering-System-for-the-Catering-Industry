package com.sun5hine.bieyun.pojo.entity;

import lombok.Data;
import java.util.List;

@Data
public class WxAiContextData {
    private Integer merchantId;
    private UserPreferences userPreferences;
    private List<RecentOrder> recentOrders;
    private List<SignatureDish> signatureDishes;
    private List<CartItem> currentCart;
    private List<AvailableDish> availableDishes;
}
