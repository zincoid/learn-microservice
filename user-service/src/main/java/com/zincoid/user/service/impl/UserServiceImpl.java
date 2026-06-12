package com.zincoid.user.service.impl;

import com.zincoid.common.domain.pojo.Result;
import com.zincoid.common.domain.pojo.User;
import com.zincoid.common.enums.UserStatus;
import com.zincoid.user.config.HotProperties;
import com.zincoid.user.config.JwtProperties;
import com.zincoid.user.mapper.UserMapper;
import com.zincoid.user.service.UserService;
import com.zincoid.user.utils.JwtTool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final PasswordEncoder passwordEncoder;
    private final JwtTool jwtTool;
    private final JwtProperties jwtProperties;
    private final UserMapper userMapper;
    private final HotProperties hotProperties;

    @Override
    public String version() {
        return hotProperties.getVersion();
    }

    @Override
    public Result login(User user) {
        // 1.查询用户
        String username = user.getUsername();
        String password = user.getPassword();
        User u = userMapper.getUserByUsername(username);
        if(u == null) {
            return Result.fail().addMsg("用户不存在");
        }
        // 2.校验是否禁用
        if (user.getStatus() == UserStatus.FROZEN) {
            return Result.fail().addMsg("用户被冻结");
        }
        // 3.校验密码
        if (!passwordEncoder.matches(password, u.getPassword())) {
            System.out.println(password);
            System.out.println(user.getPassword());
            return Result.fail().addMsg("密码错误");
        }
        // 4.生成TOKEN
        String token = jwtTool.createToken(u.getId(), jwtProperties.getTokenTTL());
        u.setPassword(null);
        return Result.success().addData("token", token).addData("user", u);
    }

    @Override
    public Result register(User user) {
        if(userMapper.getUserByUsername(user.getUsername()) != null) {
            return Result.fail().addMsg("用户已存在");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setStatus(UserStatus.NORMAL);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        if(userMapper.addUser(user)) {
            return Result.success().addMsg("用户 "+ user.getUsername() + " 注册成功");
        }
        return Result.fail().addMsg("用户 "+ user.getUsername() + " 注册失败");
    }

    @Override
    public Result cancel(Long userId) {
        if(userMapper.cancel(userId)) {
            // 关联数据库的信息删除 暂空
            return Result.success().addMsg("注销成功");
        }
        return Result.fail().addMsg("注销失败");
    }
}
