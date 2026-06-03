package com.emall.userservice.controller;

import com.emall.common.domain.pojo.Result;
import com.emall.common.domain.pojo.User;
import com.emall.common.util.UserContext;
import com.emall.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/user")
@RestController
@Slf4j
@RequiredArgsConstructor
class UserController {
    private final UserService userService;

    @PostMapping("/login")
    public Result login(@RequestBody User user){
        System.out.println("[UserService] Login : " + user);
        Result result = userService.login(user);
        if(result.getCode() == 200){
            log.info("[UserService] Login Succeeded : {}", result.getData().get("token"));
            return result;
        }
        System.out.println("[UserService] Login Failed");
        return result;
    }

    @PostMapping("/regist")
    public Result regist(@RequestBody User user){
        System.out.println("[UserService] Regist : " + user);
        Result result = userService.regist(user);
        if(result.getCode() == 200){
            log.info("[UserService] Regist Succeeded");
            return result;
        }
        log.info("[UserService] Regist Failed");
        return result;
    }

    @DeleteMapping("/cancel")
    public Result cancel(){
        Long userId = UserContext.getUser(); // WebUtil.getLoginId();
        System.out.println("[UserService] CancelUser : " + userId);
        Result result = userService.cancel(userId);
        if(result.getCode() == 200){
            log.info("[UserService] Cancel Succeeded");
            return result;
        }
        log.info("[UserService] Cancel Failed");
        return result;
    }
}
