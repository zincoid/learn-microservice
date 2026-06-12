package com.zincoid.user.controller;

import com.zincoid.common.domain.pojo.Result;
import com.zincoid.common.domain.pojo.User;
import com.zincoid.common.utils.UserContext;
import com.zincoid.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/user")
@RestController
@Slf4j
@RequiredArgsConstructor
class UserController {

    private final UserService userService;

    @GetMapping("/version")
    public String version() {
        return userService.version();
    }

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

    @PostMapping("/register")
    public Result register(@RequestBody User user){
        System.out.println("[UserService] Register : " + user);
        Result result = userService.register(user);
        if(result.getCode() == 200){
            log.info("[UserService] Register Succeeded");
            return result;
        }
        log.info("[UserService] Register Failed");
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
