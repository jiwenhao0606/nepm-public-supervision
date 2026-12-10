package com.neusoft.nepm.controller;

import com.neusoft.nepm.service.IAiAgentService;
import com.neusoft.nepm.vo.ResponseData;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/ai")
@Api(tags = "AI智能体接口")
public class AiAgentController {
    @Autowired
    private IAiAgentService service;

    @ApiOperation(value = "AI分析AQI反馈")
    @PostMapping(value = "/analyzeAqi", produces = "application/json;charset=UTF-8")
    public ResponseData<Map<String, Object>> analyzeAqi(@RequestBody Map<String, Object> request) {
        return service.analyzeAqi(request);
    }
}
