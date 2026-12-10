package com.neusoft.nepm.controller;

import com.neusoft.nepm.po.Supervisor;
import com.neusoft.nepm.service.ISupervisorService;
import com.neusoft.nepm.vo.ResponseData;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 公众监督员控制层
 */
@RestController
@RequestMapping("/supervisor")
@Api(tags = "公众监督员管理接口")
public class SupervisorController {

    @Autowired
    private ISupervisorService service;

    /**
     * 公众监督员登录接口
     * @param supervisor
     * @return
     */
    @ApiOperation(value = "公众监督员登录方法")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "telId",value = "手机号"),
            @ApiImplicitParam(name = "password",value = "密码")

    })
    @ApiResponses({
            @ApiResponse(code=1001,message = "手机号或密码格式不正确"),
            @ApiResponse(code=2001,message = "用户不存在")
    })
    @PostMapping("/getSupervisorByIdByPass")
    public ResponseData getSupervisorByIdByPass(@RequestBody Supervisor supervisor){
        return service.getSupervisorByIdByPass(supervisor);
    }

    /**
     * 根据手机号查询公众监督员信息
     * @param supervisor
     * @return
     */
    @ApiOperation(value = "根据手机号查询公众监督员信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "telId",value = "手机号")
    })
    @ApiResponses({
            @ApiResponse(code=1001,message = "手机号格式不正确"),
            @ApiResponse(code=200,message = "查询成功")
    })
    @PostMapping("/getSupervisorById")
    public ResponseData getSupervisorById(@RequestBody Supervisor supervisor){
        return service.getSupervisorById(supervisor);
    }

    /**
     * 新增公众监督员
     * @param supervisor
     * @return
     */
    @ApiOperation(value = "新增公众监督员")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "telId",value = "手机号"),
            @ApiImplicitParam(name = "password",value = "密码"),
            @ApiImplicitParam(name = "realName",value = "真实姓名")
    })
    @ApiResponses({
            @ApiResponse(code=1001,message = "参数格式不正确"),
            @ApiResponse(code=200,message = "新增成功")
    })
    @PostMapping("/saveSupervisor")
    public ResponseData saveSupervisor(@RequestBody Supervisor supervisor){
        return service.saveSupervisor(supervisor);
    }
}