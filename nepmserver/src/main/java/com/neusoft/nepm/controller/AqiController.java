package com.neusoft.nepm.controller;

import com.neusoft.nepm.service.IAqiService;
import com.neusoft.nepm.vo.ResponseData;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/aqi")
@Api(tags = "AQI等级管理接口")
public class AqiController {
    @Autowired
    private IAqiService service;

    @ApiOperation(value = "查询所有AQI等级")
    @PostMapping("/listAqiAll")
    public ResponseData listAqiAll() {
        return service.listAqiAll();
    }
}
