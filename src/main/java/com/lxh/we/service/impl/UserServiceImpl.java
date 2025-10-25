package com.lxh.we.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lxh.we.dto.LoginUser;
import com.lxh.we.entity.User;
import com.lxh.we.utils.JwtUtil;
import com.lxh.we.mapper.UserMapper;
import com.lxh.we.service.UserService;
import com.lxh.we.utils.RedisUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
* @author 21694
* @description 针对表【tb_user(用户表)】的数据库操作Service实现
* @createDate 2025-10-24 20:03:50
*/
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User>  implements UserService {

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final RedisUtil redisUtil;

    @Override
    public String login(String username, String password) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, password);
        Authentication authenticate = authenticationManager.authenticate(authenticationToken);
        LoginUser loginUser = (LoginUser) authenticate.getPrincipal();
        Long userId = loginUser.getUser().getUserId();
        String token = JwtUtil.createToken(userId);
        redisUtil.setLogin(userId,loginUser);
        return token;
    }

    @Override
    public  User register(String username, String password) {
        User user = userMapper.selectUserByUserName(username);
        if (user!=null) {
            return null;
        }
        user=new User();
        user.setUserName(username);
        user.setPassword(passwordEncoder.encode(password));
        userMapper.insertUser(user);
        return user;
    }
}




