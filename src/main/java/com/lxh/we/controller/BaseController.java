package com.lxh.we.controller;
import  com.lxh.we.enums.ResponEnum;
import com.lxh.we.vo.ResponseVo;
public class BaseController {

    protected <T> ResponseVo <T> success (T data) {
        ResponseVo <T> responseVo=new ResponseVo();
        responseVo.setCode(ResponEnum.CODE_200.getCode());
        responseVo.setMsg(ResponEnum.CODE_200.getMsg());
        responseVo.setData(data);
        return responseVo;
    }

    protected <T> ResponseVo <T> error (T data) {
        ResponseVo <T> responseVo=new ResponseVo<>();
        responseVo.setCode(ResponEnum.CODE_201.getCode());
        responseVo.setMsg(ResponEnum.CODE_201.getMsg());
        responseVo.setData(data);
        return responseVo;
    }
}
