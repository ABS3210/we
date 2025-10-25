package com.lxh.we.filter;

import com.lxh.we.utils.JwtUtil;
import com.lxh.we.utils.RedisUtil;
import com.lxh.we.dto.LoginUser;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
@RequiredArgsConstructor
public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {

    private final RedisUtil redisUtil;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token=request.getHeader("Authorization");

        if (token==null|| token.trim().isEmpty()) {
            filterChain.doFilter(request,response);
            return;
        }

        if (!JwtUtil.verifyToken(token)) {
            filterChain.doFilter(request,response);
            return;
        }

        Number userIdNumber = (Number)JwtUtil.parseToken(token).get("userId");
        Long userId = userIdNumber.longValue();
        LoginUser loginUser = redisUtil.getLogin(userId, LoginUser.class);
        if (loginUser==null) {
            filterChain.doFilter(request,response);
            return;
        }
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginUser,null,loginUser.getAuthorities());

        SecurityContextHolder.getContext().setAuthentication(authenticationToken);

        filterChain.doFilter(request,response);

    }
}
