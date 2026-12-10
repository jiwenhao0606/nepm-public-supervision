package com.neusoft.nepm.controller;

import com.neusoft.nepm.po.AqiFeedback;
import com.neusoft.nepm.service.IAqiFeedbackService;
import com.neusoft.nepm.vo.ResponseData;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/aqiFeedback")
@Api(tags = "AQI反馈管理接口")
public class AqiFeedbackController {
    @Autowired
    private IAqiFeedbackService service;

    @ApiOperation(value = "根据手机号查询AQI反馈列表")
    @PostMapping("/listAqiFeedbackByTelId")
    public ResponseData<List<AqiFeedback>> listAqiFeedbackByTelId(@RequestBody AqiFeedback aqiFeedback) {
        return service.listAqiFeedbackByTelId(aqiFeedback.getTelId());
    }

    @ApiOperation(value = "根据网格员ID查询AQI反馈列表")
    @PostMapping("/listAqiFeedbackByGmId")
    public ResponseData<List<AqiFeedback>> listAqiFeedbackByGmId(@RequestBody AqiFeedback aqiFeedback) {
        return service.listAqiFeedbackByGmId(aqiFeedback.getGmId());
    }

    @ApiOperation(value = "新增AQI反馈")
    @PostMapping("/saveAqiFeedback")
    public ResponseData<AqiFeedback> saveAqiFeedback(@RequestBody AqiFeedback aqiFeedback) {
        return service.saveAqiFeedback(aqiFeedback);
    }

    @ApiOperation(value = "根据ID查询AQI反馈")
    @PostMapping("/getAqiFeedbackById")
    public ResponseData<AqiFeedback> getAqiFeedbackById(@RequestBody AqiFeedback aqiFeedback) {
        return service.getAqiFeedbackById(aqiFeedback.getAfId());
    }

    @ApiOperation(value = "分配AQI反馈给网格员")
    @PostMapping("/updateAqiFeedbackAssign")
    public ResponseData<Integer> updateAqiFeedbackAssign(@RequestBody AqiFeedback aqiFeedback) {
        return service.updateAqiFeedbackAssign(aqiFeedback);
    }

    @ApiOperation(value = "更新AQI反馈状态")
    @PostMapping("/updateAqiFeedbackState")
    public ResponseData<Integer> updateAqiFeedbackState(@RequestBody AqiFeedback aqiFeedback) {
        return service.updateAqiFeedbackState(aqiFeedback);
    }

    @ApiOperation(value = "分页查询AQI反馈（含关联信息）")
    @PostMapping("/listAqiFeedbackPage")
    public Map<String, Object> listAqiFeedbackPage(@RequestBody Map<String, Object> params) {
        Integer pageNum = toInt(params.get("pageNum"), 1);
        Integer pageSize = toInt(params.get("maxPageNum"), 10);

        AqiFeedback aqiFeedback = new AqiFeedback();

        // state：前端发送字符串 "0"/"1"，需安全转换为 Integer
        Object stateObj = params.get("state");
        if (stateObj != null && !stateObj.toString().isEmpty()) {
            aqiFeedback.setState(toInt(stateObj, null));
        }

        // 其他过滤条件
        Object provinceIdObj = params.get("provinceId");
        if (provinceIdObj != null) {
            aqiFeedback.setProvinceId(toInt(provinceIdObj, 0));
        }
        Object cityIdObj = params.get("cityId");
        if (cityIdObj != null) {
            aqiFeedback.setCityId(toInt(cityIdObj, 0));
        }
        Object estimatedGradeObj = params.get("estimatedGrade");
        if (estimatedGradeObj != null) {
            aqiFeedback.setEstimatedGrade(toInt(estimatedGradeObj, 0));
        }
        // afDate 参数传递（之前遗漏）
        Object afDateObj = params.get("afDate");
        if (afDateObj != null) {
            aqiFeedback.setAfDate(afDateObj.toString());
        }
        // telId（给网格员端使用）
        if (params.containsKey("telId")) {
            aqiFeedback.setTelId((String) params.get("telId"));
        }
        if (params.containsKey("gmId")) {
            aqiFeedback.setGmId(toInt(params.get("gmId"), null));
        }

        ResponseData<Map<String, Object>> resp = service.listAqiFeedbackPage(pageNum, pageSize, aqiFeedback);
        Map<String, Object> result = resp.getResult();
        Map<String, Object> map = new HashMap<>();
        map.put("list", result.get("records"));
        map.put("totalRow", result.get("total"));
        map.put("maxPageNum", pageSize);
        return map;
    }

    /**
     * 安全地将 Object 转为 Integer（兼容 String、Integer、Double 等 JSON 反序列化类型）
     */
    private Integer toInt(Object value, Integer defaultValue) {
        if (value == null) return defaultValue;
        if (value instanceof Integer) return (Integer) value;
        if (value instanceof Number) return ((Number) value).intValue();
        try {
            String str = value.toString().trim();
            if (str.isEmpty()) return defaultValue;
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
