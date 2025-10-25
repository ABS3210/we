package com.lxh.we.enums;

public enum ResponEnum {

    CODE_200(200,"请求成功"),
    CODE_201(201,"请求失败");

    private Integer code;

    private String msg;


    ResponEnum (Integer code,String msg) {
        this.code=code;
        this.msg=msg;
    }

    public Integer getCode () {
        return code;
    }

    public String getMsg () {
        return msg;
    }



}
