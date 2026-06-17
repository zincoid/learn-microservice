package com.zincoid.common.interceptor;

import com.zincoid.common.utils.UserContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
public class UserInfoInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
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
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        UserContext.removeUser();
        log.info("[UserInfoInterceptor] UserInfo Cleaned");
    }
}
