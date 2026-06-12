package com.zincoid.user.service;

import com.zincoid.common.domain.pojo.Result;
import com.zincoid.common.domain.pojo.User;

public interface UserService {

    String version();

    Result login(User user);

    Result register(User user);

    Result cancel(Long userId);
}
