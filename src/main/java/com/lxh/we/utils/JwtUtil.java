package com.lxh.we.utils;

import cn.hutool.jwt.JWT;
import cn.hutool.jwt.signers.JWTSigner;
import cn.hutool.jwt.signers.JWTSignerUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtUtil {

    private static final String SECRET_KEY="lxh@1936";

    private static final Long EXPIRE_TIME=60*60*24*1000L; // 24小时，转换为毫秒

    private static final JWTSigner signer= JWTSignerUtil.hs256(SECRET_KEY.getBytes());

    public static String createToken(Long userId) {
        Map<String,Object> map=new HashMap<>();
        map.put("userId",userId);
        return JWT
                .create()
                .addPayloads(map)
                .setSigner(signer)
                .setExpiresAt(new Date(System.currentTimeMillis()+EXPIRE_TIME))
                .sign();
    }

    public static Map<String,Object> parseToken(String token){
        return JWT
                .of(token)
                .setSigner(signer)
                .getPayloads();
    }

    public static boolean verifyToken(String token){
        return JWT
                .of(token)
                .setSigner(signer)
                .verify();
    }













}
