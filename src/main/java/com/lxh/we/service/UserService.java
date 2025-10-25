package com.lxh.we.service;

import com.lxh.we.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 21694
* @description 针对表【tb_user(用户表)】的数据库操作Service
* @createDate 2025-10-24 20:03:50
*/
public interface UserService extends IService<User> {

    String login(String username, String password);

    User register(String username, String password);

}
