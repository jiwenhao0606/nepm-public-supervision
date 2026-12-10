package com.neusoft.nepm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neusoft.nepm.mapper.*;
import com.neusoft.nepm.po.*;
import com.neusoft.nepm.service.IStatisticsService;
import com.neusoft.nepm.utils.StringUtils;
import com.neusoft.nepm.vo.ResponseData;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatisticsServiceImpl implements IStatisticsService {

    @Resource
    private StatisticsMapper statisticsMapper;
    @Resource
    private GridProvinceMapper gridProvinceMapper;
    @Resource
    private GridCityMapper gridCityMapper;
    @Resource
    private AqiMapper aqiMapper;
    @Resource
    private GridMemberMapper gridMemberMapper;
    @Resource
    private SupervisorMapper supervisorMapper;
    @Resource
    private StringUtils stringUtils;

    /**
     * 批量填充 Statistics 的关联对象（province / city / aqi / gridMember / supervisor）
     */
    private void fillRelatedObjects(List<Statistics> list) {
        if (list == null || list.isEmpty()) return;

        Set<Integer> provinceIds = list.stream().map(Statistics::getProvinceId).filter(id -> id != null && id > 0).collect(Collectors.toSet());
        Set<Integer> cityIds = list.stream().map(Statistics::getCityId).filter(id -> id != null && id > 0).collect(Collectors.toSet());
        Set<Integer> aqiIds = list.stream().map(Statistics::getAqiId).filter(id -> id != null && id > 0).collect(Collectors.toSet());
        Set<Integer> gmIds = list.stream().map(Statistics::getGmId).filter(id -> id != null && id > 0).collect(Collectors.toSet());
        Set<String> fdIds = list.stream().map(Statistics::getFdId).filter(Objects::nonNull).collect(Collectors.toSet());

        Map<Integer, GridProvince> provinceMap = new HashMap<>();
        if (!provinceIds.isEmpty()) {
            LambdaQueryWrapper<GridProvince> pw = new LambdaQueryWrapper<>();
            pw.in(GridProvince::getProvinceId, provinceIds);
            gridProvinceMapper.selectList(pw).forEach(p -> provinceMap.put(p.getProvinceId(), p));
        }

        Map<Integer, GridCity> cityMap = new HashMap<>();
        if (!cityIds.isEmpty()) {
            LambdaQueryWrapper<GridCity> cw = new LambdaQueryWrapper<>();
            cw.in(GridCity::getCityId, cityIds);
            gridCityMapper.selectList(cw).forEach(c -> cityMap.put(c.getCityId(), c));
        }

        Map<Integer, Aqi> aqiMap = new HashMap<>();
        if (!aqiIds.isEmpty()) {
            LambdaQueryWrapper<Aqi> aw = new LambdaQueryWrapper<>();
            aw.in(Aqi::getAqiId, aqiIds);
            aqiMapper.selectList(aw).forEach(a -> aqiMap.put(a.getAqiId(), a));
        }

        Map<Integer, GridMember> gmMap = new HashMap<>();
        if (!gmIds.isEmpty()) {
            LambdaQueryWrapper<GridMember> gw = new LambdaQueryWrapper<>();
            gw.in(GridMember::getGmId, gmIds);
            gridMemberMapper.selectList(gw).forEach(g -> gmMap.put(g.getGmId(), g));
        }

        Map<String, Supervisor> supervisorMap = new HashMap<>();
        if (!fdIds.isEmpty()) {
            LambdaQueryWrapper<Supervisor> sw = new LambdaQueryWrapper<>();
            sw.in(Supervisor::getTelId, fdIds);
            supervisorMapper.selectList(sw).forEach(s -> supervisorMap.put(s.getTelId(), s));
        }

        for (Statistics s : list) {
            if (s.getProvinceId() != null && s.getProvinceId() > 0) s.setGridProvince(provinceMap.get(s.getProvinceId()));
            if (s.getCityId() != null && s.getCityId() > 0) s.setGridCity(cityMap.get(s.getCityId()));
            if (s.getAqiId() != null && s.getAqiId() > 0) s.setAqi(aqiMap.get(s.getAqiId()));
            if (s.getGmId() != null && s.getGmId() > 0) s.setGridMember(gmMap.get(s.getGmId()));
            if (s.getFdId() != null) s.setSupervisor(supervisorMap.get(s.getFdId()));
        }
    }

    @Override
    public ResponseData<Integer> saveStatistics(Statistics statistics) {
        if (statistics == null) {
            return ResponseData.error(401, "statistics cannot be null");
        }
        int result = statisticsMapper.insert(statistics);
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<Statistics> getStatisticsById(Integer id) {
        if (id == null) {
            return ResponseData.error(401, "id cannot be null");
        }
        Statistics result = statisticsMapper.getStatisticsById(id);
        if (result != null) {
            fillRelatedObjects(Collections.singletonList(result));
        }
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<Map<String, Object>> listStatisticsPage(Integer pageNum, Integer pageSize, Statistics statistics) {
        Page<Statistics> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Statistics> wrapper = new LambdaQueryWrapper<>();

        // 修复：0 代表"全部"，不加过滤
        if (statistics.getProvinceId() != null && statistics.getProvinceId() > 0) {
            wrapper.eq(Statistics::getProvinceId, statistics.getProvinceId());
        }
        if (statistics.getCityId() != null && statistics.getCityId() > 0) {
            wrapper.eq(Statistics::getCityId, statistics.getCityId());
        }
        if (statistics.getAqiId() != null && statistics.getAqiId() > 0) {
            wrapper.eq(Statistics::getAqiId, statistics.getAqiId());
        }
        if (statistics.getConfirmDate() != null && !statistics.getConfirmDate().isEmpty()) {
            wrapper.eq(Statistics::getConfirmDate, statistics.getConfirmDate());
        }
        if (statistics.getFdId() != null && !statistics.getFdId().isEmpty()) {
            wrapper.eq(Statistics::getFdId, statistics.getFdId());
        }
        if (statistics.getGmId() != null && statistics.getGmId() > 0) {
            wrapper.eq(Statistics::getGmId, statistics.getGmId());
        }

        wrapper.orderByDesc(Statistics::getConfirmDate, Statistics::getConfirmTime);

        Page<Statistics> result = statisticsMapper.selectPage(page, wrapper);
        // 批量填充关联对象
        fillRelatedObjects(result.getRecords());

        Map<String, Object> map = new HashMap<>();
        map.put("total", result.getTotal());
        map.put("records", result.getRecords());
        map.put("pages", result.getPages());
        return ResponseData.success(map);
    }

    @Override
    public ResponseData<List<Map<String, Object>>> listProvinceItemTotalStatis() {
        List<Map<String, Object>> result = statisticsMapper.listProvinceItemTotalStatis();
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<Long> getAqiCount() {
        Long result = statisticsMapper.getAqiCount();
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<Long> getAqiGoodCount() {
        Long result = statisticsMapper.getAqiGoodCount();
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<Long> getProvinceCoverage() {
        Long result = statisticsMapper.getProvinceCoverage();
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<Long> getCityCoverage() {
        Long result = statisticsMapper.getCityCoverage();
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<List<Map<String, Object>>> listAqiTrendTotalStatis() {
        List<Map<String, Object>> result = statisticsMapper.listAqiTrendTotalStatis();
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<List<Map<String, Object>>> listAqiDistributeTotalStatis() {
        List<Map<String, Object>> result = statisticsMapper.listAqiDistributeTotalStatis();
        return ResponseData.success(result);
    }
}
