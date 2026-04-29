package com.sun5hine.bieyun.filter;

import com.sun5hine.bieyun.utils.CurrentHolder;
import com.sun5hine.bieyun.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebFilter(urlPatterns = "/*")
public class tokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        String requestURI = request.getRequestURI();//获取请求路径
        if (requestURI.contains("/login") || requestURI.contains("/register") || requestURI.contains("/common/wxuser/upload") || requestURI.contains("/common/merchant/upload")) {//登录请求不拦截
            log.info("登录或注册请求或头像,放行");
            filterChain.doFilter(request, response);//放行
            return;
        }
        String token = request.getHeader("token");//获取请求头中的token
        if (token == null || token.isEmpty()) {//令牌为空
            log.info("令牌为空,拦截");
            response.setStatus(401);//设置响应状态码401(未认证)
            return;
        }
        //令牌不为空,解析令牌
        try {
            Claims claims = JwtUtils.parseJWT(token);//解析令牌
            Integer userId = Integer.valueOf(claims.get("id").toString());//获取id
            CurrentHolder.setCurrentId(userId);//将用户id保存到当前线程中
            log.info("当前员工id为:{},存储到线程中", userId);
        } catch (Exception e) {//令牌错误
            log.info("令牌错误,拦截");
            response.setStatus(401);//设置响应状态码401(未认证)
            return;
        }
        log.info("令牌正确,放行");
        filterChain.doFilter(request, response);///放行
        log.info("运行完事务后删除当前线程中的数据");
        CurrentHolder.remove();//运行完事务后删除当前线程中的数据
    }
}
