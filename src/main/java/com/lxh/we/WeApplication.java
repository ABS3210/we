package com.lxh.we;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@MapperScan("com.lxh.we.mapper")
@SpringBootApplication
public class WeApplication {

    public static void main(String[] args) {
        SpringApplication.run(WeApplication.class, args);
    }



}
