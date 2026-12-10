package com.neusoft.nepm.controller;

import com.neusoft.nepm.po.Admins;
import com.neusoft.nepm.service.IAdminsService;
import com.neusoft.nepm.vo.ResponseData;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admins")
@Api(tags = "管理员管理接口")
public class AdminsController {
    @Autowired
    private IAdminsService service;

    @ApiOperation(value = "管理员登录")
    @PostMapping("/getAdminsByCodeByPass")
    public ResponseData getAdminsByCodeByPass(@RequestBody Admins admins) {
        System.out.println(admins);
        return service.getAdminsByCodeByPass(admins);
    }
}
