package com.sun5hine.bieyun.interceptor;

import com.sun5hine.bieyun.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class tokenItct implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        String requestURI = request.getRequestURI();//获取请求路径
//        if (requestURI.contains("/login")){//登录请求不拦截
//            log.info("登录请求,放行");
//            return true;//放行
//
//        }
        //上面的可以省略，但是要在配置类中设置

        String token = request.getHeader("token");//获取请求头中的token
        if (token==null || token.isEmpty()){//令牌为空
            log.info("令牌为空,拦截");
            response.setStatus(401);//设置响应状态码401(未认证)
            return false;
        }
        //令牌不为空,解析令牌
        try {
            JwtUtils.parseJWT(token);//解析令牌
        } catch (Exception e) {//令牌错误
            log.info("令牌错误,拦截");
            response.setStatus(401);//设置响应状态码401(未认证)
            return false;
        }
        log.info("令牌正确,放行");
        return true;//放行
    }
}
