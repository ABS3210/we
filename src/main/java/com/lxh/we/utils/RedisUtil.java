package com.lxh.we.utils;

import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.TimeoutUtils;
import org.springframework.stereotype.Component;
import com.lxh.we.constants.constants;

import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class RedisUtil {

    private final StringRedisTemplate stringRedisTemplate;

    public void setLogin (Long userId,Object value) {
        String json= JSONUtil.toJsonStr(value);
        stringRedisTemplate.opsForHash().put(constants.LOGIN_KEY,userId.toString(),json);
        stringRedisTemplate.expire(constants.LOGIN_KEY,constants.LOGIN_EXPIRE_TIME,TimeUnit.MINUTES);
    }

    public <T> T getLogin  (Long userId,Class <T> type) {
      return JSONUtil.toBean((String)stringRedisTemplate.opsForHash().get(constants.LOGIN_KEY,userId.toString()),type);
    }
}


