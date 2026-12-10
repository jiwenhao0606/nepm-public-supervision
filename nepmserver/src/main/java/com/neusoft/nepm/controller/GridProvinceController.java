package com.neusoft.nepm.controller;

import com.neusoft.nepm.service.IGridProvinceService;
import com.neusoft.nepm.vo.ResponseData;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gridProvince")
@Api(tags = "省份管理接口")
public class GridProvinceController {
    @Autowired
    private IGridProvinceService service;

    @ApiOperation(value = "查询所有省份")
    @PostMapping("/listGridProvinceAll")
    public ResponseData listGridProvinceAll() {
        return service.listGridProvinceAll();
    }
}
