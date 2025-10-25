package com.lxh.we.mapper;

import com.lxh.we.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
* @author 21694
* @description 针对表【tb_user(用户表)】的数据库操作Mapper
* @createDate 2025-10-24 20:03:50
* @Entity com/lxh/we.entity.User
*/

public interface UserMapper extends BaseMapper<User> {

    User selectUserByUserName (@Param("userName") String userName);

    Integer insertUser(@Param("user") User user);
}




