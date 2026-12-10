package com.neusoft.nepm.controller;

import com.neusoft.nepm.po.Statistics;
import com.neusoft.nepm.service.IStatisticsService;
import com.neusoft.nepm.vo.ResponseData;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/statistics")
@Api(tags = "统计管理接口")
public class StatisticsController {

    @Autowired
    private IStatisticsService service;

    @ApiOperation(value = "新增统计数据")
    @PostMapping("/saveStatistics")
    public ResponseData<Integer> saveStatistics(@RequestBody Statistics statistics) {
        return service.saveStatistics(statistics);
    }

    @ApiOperation(value = "根据ID查询统计数据（含关联信息）")
    @PostMapping("/getStatisticsById")
    public ResponseData<Statistics> getStatisticsById(@RequestBody Statistics statistics) {
        return service.getStatisticsById(statistics.getId());
    }

    @ApiOperation(value = "分页查询统计数据（含关联信息）")
    @PostMapping("/listStatisticsPage")
    public Map<String, Object> listStatisticsPage(@RequestBody Map<String, Object> params) {
        Integer pageNum  = toInt(params.get("pageNum"),  1);
        Integer pageSize = toInt(params.get("maxPageNum"), 10);

        Statistics statistics = new Statistics();

        Object provinceIdObj = params.get("provinceId");
        if (provinceIdObj != null) statistics.setProvinceId(toInt(provinceIdObj, 0));

        Object cityIdObj = params.get("cityId");
        if (cityIdObj != null) statistics.setCityId(toInt(cityIdObj, 0));

        Object aqiIdObj = params.get("aqiId");
        if (aqiIdObj != null) statistics.setAqiId(toInt(aqiIdObj, 0));

        Object gmIdObj = params.get("gmId");
        if (gmIdObj != null) statistics.setGmId(toInt(gmIdObj, 0));

        // confirmDate：日期字符串，之前遗漏，现在补全
        Object confirmDateObj = params.get("confirmDate");
        if (confirmDateObj != null && !confirmDateObj.toString().isEmpty()) {
            statistics.setConfirmDate(confirmDateObj.toString());
        }

        // fdId（公众监督员手机号，给监督员端使用）
        Object fdIdObj = params.get("fdId");
        if (fdIdObj != null && !fdIdObj.toString().isEmpty()) {
            statistics.setFdId(fdIdObj.toString());
        }

        ResponseData<Map<String, Object>> resp = service.listStatisticsPage(pageNum, pageSize, statistics);
        Map<String, Object> result = resp.getResult();
        Map<String, Object> map = new HashMap<>();
        map.put("list", result.get("records"));
        map.put("totalRow", result.get("total"));
        map.put("maxPageNum", pageSize);
        return map;
    }

    @ApiOperation(value = "查询省份项目统计")
    @PostMapping("/listProvinceItemTotalStatis")
    public ResponseData<List<Map<String, Object>>> listProvinceItemTotalStatis() {
        return service.listProvinceItemTotalStatis();
    }

    @ApiOperation(value = "获取AQI总数")
    @PostMapping("/getAqiCount")
    public ResponseData<Long> getAqiCount() {
        return service.getAqiCount();
    }

    @ApiOperation(value = "获取AQI优良天数")
    @PostMapping("/getAqiGoodCount")
    public ResponseData<Long> getAqiGoodCount() {
        return service.getAqiGoodCount();
    }

    @ApiOperation(value = "获取省份覆盖率")
    @PostMapping("/getProvinceCoverage")
    public ResponseData<Long> getProvinceCoverage() {
        return service.getProvinceCoverage();
    }

    @ApiOperation(value = "获取城市覆盖率")
    @PostMapping("/getCityCoverage")
    public ResponseData<Long> getCityCoverage() {
        return service.getCityCoverage();
    }

    @ApiOperation(value = "查询AQI趋势统计")
    @PostMapping("/listAqiTrendTotalStatis")
    public ResponseData<List<Map<String, Object>>> listAqiTrendTotalStatis() {
        return service.listAqiTrendTotalStatis();
    }

    @ApiOperation(value = "查询AQI分布统计")
    @PostMapping("/listAqiDistributeTotalStatis")
    public ResponseData<List<Map<String, Object>>> listAqiDistributeTotalStatis() {
        return service.listAqiDistributeTotalStatis();
    }

    /**
     * 安全地将 Object 转为 Integer（兼容 String / Integer / Double 等 JSON 反序列化类型）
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
