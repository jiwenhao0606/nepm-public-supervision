package com.neusoft.nepm.controller;

import com.neusoft.nepm.po.GridCity;
import com.neusoft.nepm.service.IGridCityService;
import com.neusoft.nepm.vo.ResponseData;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gridCity")
@Api(tags = "城市管理接口")
public class GridCityController {
    @Autowired
    private IGridCityService service;

    @ApiOperation(value = "根据省份ID查询城市列表")
    @PostMapping("/listGridCityByProvinceId")
    public ResponseData listGridCityByProvinceId(@RequestBody GridCity gridCity) {
        return service.listGridCityByProvinceId(gridCity.getProvinceId());
    }
}
