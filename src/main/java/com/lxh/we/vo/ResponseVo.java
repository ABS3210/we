package com.lxh.we.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.lxh.we.constants.constants;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseVo <T>{

    private Integer code;

    private String msg;

    private T data;


}
