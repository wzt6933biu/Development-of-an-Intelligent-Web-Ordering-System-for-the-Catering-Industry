package com.sun5hine.bieyun.service.wxuser.serviceImpl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun5hine.bieyun.mapper.WxLoginMapper;
import com.sun5hine.bieyun.pojo.dto.WxLoginDTO;
import com.sun5hine.bieyun.pojo.entity.Wxuser;
import com.sun5hine.bieyun.pojo.vo.WxLoginVO;
import com.sun5hine.bieyun.service.wxuser.WxLoginService;
import com.sun5hine.bieyun.utils.CurrentHolder;
import com.sun5hine.bieyun.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class WxLoginServiceImpl implements WxLoginService {
    
    @Autowired
    private WxLoginMapper wxLoginMapper;
    
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    @Value("${wechat.app-id}")
    private String appId;
    
    @Value("${wechat.app-secret}")
    private String appSecret;

    @Override
    public WxLoginVO login(WxLoginDTO wxLoginDTO) {
        log.info("微信登录请求, code: {}", wxLoginDTO.getCode());
        String openid = getOpenidByCode(wxLoginDTO.getCode());
        
        log.info("获取到openid: {}", openid);
        
        Wxuser userInfo = wxLoginMapper.login(openid);
        
        if (userInfo != null) {
            if (userInfo.getStatus() == 0) {
                throw new RuntimeException("账号已被禁用");
            }
            
            log.info("用户已存在, id: {}", userInfo.getId());
            return buildLoginResult(userInfo);
        } else {
            log.info("用户不存在，开始注册");
            Wxuser newUser = new Wxuser();
            newUser.setOpenid(openid);
            newUser.setUsername(wxLoginDTO.getUsername());
            newUser.setAvatar(wxLoginDTO.getAvatar());
            newUser.setStatus(1);
            
            wxLoginMapper.register(newUser);
            
            Wxuser registeredUser = wxLoginMapper.login(openid);
            log.info("注册成功, id: {}", registeredUser.getId());
            
            return buildLoginResult(registeredUser);
        }
    }

    @Override
    public Wxuser info() {
        log.info("获取用户信息");
        Integer userId = CurrentHolder.getCurrentId();
        if (userId == null) {
            throw new RuntimeException("未登录或登录已过期");
        }
        return wxLoginMapper.info(userId);
    }

    private WxLoginVO buildLoginResult(Wxuser user) {
        WxLoginVO wxLoginVO = new WxLoginVO();
        wxLoginVO.setUserInfo(user);
        
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", user.getId());
        claims.put("openid", user.getOpenid());
        claims.put("username", user.getUsername());
        String token = JwtUtils.generateJwt(claims);
        wxLoginVO.setToken(token);
        
        log.info("登录成功, token已生成");
        return wxLoginVO;
    }
    
    private String getOpenidByCode(String code) {
        String url = "https://api.weixin.qq.com/sns/jscode2session?appid=" 
                + appId + "&secret=" + appSecret + "&js_code=" + code + "&grant_type=authorization_code";
        
        log.info("调用微信接口");
        
        try {
            java.net.HttpURLConnection conn = (java.net.HttpURLConnection) new java.net.URL(url).openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            
            int responseCode = conn.getResponseCode();
            log.info("HTTP响应码: {}", responseCode);
            
            java.io.InputStream inputStream = responseCode == 200 ? conn.getInputStream() : conn.getErrorStream();
            java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.InputStreamReader(inputStream));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            
            String jsonResponse = response.toString();
            log.info("微信接口返回: {}", jsonResponse);
            
            JsonNode jsonNode = objectMapper.readTree(jsonResponse);
            
            if (jsonNode.has("errcode")) {
                int errcode = jsonNode.get("errcode").asInt();
                String errmsg = jsonNode.has("errmsg") ? jsonNode.get("errmsg").asText() : "未知错误";
                log.error("微信接口返回错误, errcode: {}, errmsg: {}", errcode, errmsg);
                throw new RuntimeException("微信接口错误 [" + errcode + "]: " + errmsg);
            }
            
            if (!jsonNode.has("openid")) {
                log.error("微信返回数据中缺少openid字段, 返回数据: {}", jsonResponse);
                throw new RuntimeException("微信返回数据中缺少openid字段");
            }
            
            String openid = jsonNode.get("openid").asText();
            log.info("成功获取openid: {}", openid);
            
            return openid;
            
        } catch (Exception e) {
            log.error("获取openid失败", e);
            throw new RuntimeException("获取openid失败: " + e.getMessage());
        }
    }
}
