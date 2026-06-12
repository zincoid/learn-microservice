package com.zincoid.common.interceptor;

import com.zincoid.common.utils.UserContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
public class UserInfoInterceptor implements HandlerInterceptor {

    // 进入微服务前拦截获取userId, 拦截器在com.zincoid.common.config.MvcConfig内注册
    // 微服务全局拦截器使用方法:
    // 1. 引入 common 依赖
    // <dependency>
    //      <groupId>com.zincoid</groupId>
    //      <artifactId>common</artifactId>
    //      <version>0.0.1-SNAPSHOT</version>
    //      <scope>compile</scope>
    // </dependency>
    // 2. 添加 yaml 配置 (弃用 自动判断)
    // userInfoInterceptor:
    //     enable: true

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1.获取登录用户信息
        String userId = request.getHeader("user-info");
        // 2.判断是否获取用户
        if(userId != null) {
            UserContext.setUser(Long.valueOf(userId));
            log.info("[UserInfoInterceptor] UserInfo Loaded - UserID: {}", userId);
        } else {
            log.info("[UserInfoInterceptor] No UserInfo");
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        UserContext.removeUser();
        log.info("[UserInfoInterceptor] UserInfo Cleaned");
    }
}
