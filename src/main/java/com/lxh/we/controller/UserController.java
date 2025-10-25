package com.lxh.we.controller;

import com.lxh.we.entity.User;
import com.lxh.we.service.UserService;
import com.lxh.we.vo.ResponseVo;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController extends BaseController {

    private final UserService userService;

    /**
     *  登录
     * */

    @PostMapping("/login")
    public ResponseVo login (@RequestParam @NotNull String username,@RequestParam @NotNull String password) {
        String token = userService.login(username, password);
        return success(token);
    }

    /**
     *  注册
     * */
    @PostMapping("/register")
    public ResponseVo register (@RequestParam  @NotNull String username, @RequestParam @NotNull String password) {
        User user = userService.register(username, password);
        if (user==null) {
            return error("用户已存在");
        }
        return success("注册成功");
    }
    /**
     *  hello word
     * */
    @GetMapping("/hello")
    public ResponseVo hello () {
        return success("hello word");
    }



}
