package com.lxh.we.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 用户表
 * @TableName tb_user
 */
@TableName(value ="tb_user")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User implements Serializable {



    /**
     * 用户id
     */
    @TableId
    private Long userId;

    /**
     * 昵称
     */
    private String userName;

    /**
     * 密码
     */
    private String password;


}