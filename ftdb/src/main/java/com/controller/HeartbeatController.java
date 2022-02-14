package com.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.common.fastjson.JsonResult;

@RestController
public class HeartbeatController {

    @RequestMapping("/heartbeat")
    public JsonResult heartbeat(){
        return JsonResult.success();
    }
}
