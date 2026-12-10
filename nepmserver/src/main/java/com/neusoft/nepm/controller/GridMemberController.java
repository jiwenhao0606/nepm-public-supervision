package com.neusoft.nepm.controller;

import com.neusoft.nepm.po.GridMember;
import com.neusoft.nepm.service.IGridMemberService;
import com.neusoft.nepm.vo.ResponseData;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gridMember")
@Api(tags = "网格员管理接口")
public class GridMemberController {
    @Autowired
    private IGridMemberService service;

    @ApiOperation(value = "网格员登录")
    @PostMapping("/getGridMemberByCodeByPass")
    public ResponseData getGridMemberByCodeByPass(@RequestBody GridMember gridMember) {
        System.out.println(gridMember);
        return service.getGridMemberByCodeByPass(gridMember);
    }

    @ApiOperation(value = "根据省份ID查询网格员列表")
    @PostMapping("/listGridMemberByProvinceId")
    public ResponseData listGridMemberByProvinceId(@RequestBody GridMember gridMember) {
        return service.listGridMemberByProvinceId(gridMember.getProvinceId());
    }
}
