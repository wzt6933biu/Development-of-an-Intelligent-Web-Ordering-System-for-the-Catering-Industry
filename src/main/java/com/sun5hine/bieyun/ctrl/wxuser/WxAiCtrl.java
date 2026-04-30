package com.sun5hine.bieyun.ctrl.wxuser;

import com.sun5hine.bieyun.pojo.dto.WxAiChatDTO;
import com.sun5hine.bieyun.pojo.result.Result;
import com.sun5hine.bieyun.pojo.vo.AiChatVO;
import com.sun5hine.bieyun.service.wxuser.WxAiService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/wxuser/ai")
@Slf4j
public class WxAiCtrl {

    @Autowired
    private WxAiService wxAiService;

    @PostMapping("/chat")
    public Result chat(@RequestBody WxAiChatDTO chatDTO) {
        try {
            AiChatVO result = wxAiService.chat(chatDTO);
            return Result.success(result);
        } catch (Exception e) {
            log.error("用户AI对话异常", e);
            return Result.error("AI服务异常，请稍后重试");
        }
    }

    @GetMapping("/preferences")
    public Result getUserPreferences() {
        Map<String, Object> preferences = new HashMap<>();
        preferences.put("avoidIngredients", new ArrayList<>());
        preferences.put("spicyLevel", "medium");
        preferences.put("priceRange", Map.of("min", 15, "max", 60));
        
        return Result.success(preferences);
    }

    @GetMapping("/order-summary")
    public Result getOrderSummary(@RequestParam(defaultValue = "10") Integer limit) {
        Map<String, Object> result = new HashMap<>();
        
        List<Map<String, Object>> favoriteDishes = new ArrayList<>();
        Map<String, Object> dish1 = new HashMap<>();
        dish1.put("name", "红烧肉");
        dish1.put("orderCount", 5);
        favoriteDishes.add(dish1);
        
        Map<String, Object> dish2 = new HashMap<>();
        dish2.put("name", "麻婆豆腐");
        dish2.put("orderCount", 3);
        favoriteDishes.add(dish2);
        
        result.put("favoriteDishes", favoriteDishes);
        
        return Result.success(result);
    }

    @GetMapping("/dish/signature")
    public Result getSignatureDishes(@RequestParam(required = false, defaultValue = "1") Integer merchantId) {
        Map<String, Object> result = new HashMap<>();
        
        List<Map<String, Object>> signatureDishes = new ArrayList<>();
        
        Map<String, Object> dish1 = new HashMap<>();
        dish1.put("id", 1);
        dish1.put("name", "招牌烤鸭");
        dish1.put("price", 88.0);
        dish1.put("sales", 120);
        dish1.put("rating", 4.8);
        dish1.put("tags", Arrays.asList("招牌", "必点"));
        dish1.put("image", "/images/duck.jpg");
        signatureDishes.add(dish1);
        
        Map<String, Object> dish2 = new HashMap<>();
        dish2.put("id", 2);
        dish2.put("name", "清蒸鲈鱼");
        dish2.put("price", 58.0);
        dish2.put("sales", 80);
        dish2.put("rating", 4.9);
        dish2.put("tags", Arrays.asList("清淡", "招牌"));
        dish2.put("image", "/images/fish.jpg");
        signatureDishes.add(dish2);
        
        result.put("signatureDishes", signatureDishes);
        
        return Result.success(result);
    }
}
