package com.zufe.cz.service;

import com.zufe.cz.pojo.User;

public interface UserService {
    User findByUsername(String username);

    void register(String username, String password);

    //更新用户信息
    void update(User user);

    //更新用户头像
    void updateAvatar(String avatarUrl);

    //更新用户密码
    void updatePwd(String newPwd);
}
