package com.neusoft.nepm.service.impl;
import com.neusoft.nepm.po.*;
import com.neusoft.nepm.mapper.*;
import com.neusoft.nepm.service.IAqiFeedbackService;
import com.neusoft.nepm.vo.ResponseData;
import com.neusoft.nepm.utils.StringUtils;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

@Service
public class AqiFeedbackServiceImpl implements IAqiFeedbackService {
    @Resource
    private AqiFeedbackMapper aqiFeedbackMapper;
    @Resource
    private SupervisorMapper supervisorMapper;
    @Resource
    private GridProvinceMapper gridProvinceMapper;
    @Resource
    private GridCityMapper gridCityMapper;
    @Resource
    private AqiMapper aqiMapper;
    @Resource
    private GridMemberMapper gridMemberMapper;
    @Resource
    private StringUtils stringUtils;

    private String getCurDate() {
        return java.time.LocalDate.now().toString();
    }
    private String getCurTime() {
        return java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    /**
     * 批量填充 AqiFeedback 的关联对象（supervisor / gridProvince / gridCity / aqi）
     * 使用批量查询避免 N+1 问题
     */
    private void fillRelatedObjects(List<AqiFeedback> list) {
        if (list == null || list.isEmpty()) return;

        // 1. 收集所有 ID 集合
        Set<String> telIds = list.stream().map(AqiFeedback::getTelId).filter(Objects::nonNull).collect(Collectors.toSet());
        Set<Integer> provinceIds = list.stream().map(AqiFeedback::getProvinceId).filter(id -> id != null && id > 0).collect(Collectors.toSet());
        Set<Integer> cityIds = list.stream().map(AqiFeedback::getCityId).filter(id -> id != null && id > 0).collect(Collectors.toSet());
        Set<Integer> aqiIds = list.stream().map(AqiFeedback::getEstimatedGrade).filter(id -> id != null && id > 0).collect(Collectors.toSet());

        // 2. 批量查询关联数据并转为 Map
        Map<String, Supervisor> supervisorMap = new HashMap<>();
        if (!telIds.isEmpty()) {
            LambdaQueryWrapper<Supervisor> sw = new LambdaQueryWrapper<>();
            sw.in(Supervisor::getTelId, telIds);
            supervisorMapper.selectList(sw).forEach(s -> supervisorMap.put(s.getTelId(), s));
        }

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
        Set<Integer> gmIds = list.stream().map(AqiFeedback::getGmId).filter(id -> id != null && id > 0).collect(Collectors.toSet());
        if (!gmIds.isEmpty()) {
            LambdaQueryWrapper<GridMember> gmw = new LambdaQueryWrapper<>();
            gmw.in(GridMember::getGmId, gmIds);
            gridMemberMapper.selectList(gmw).forEach(g -> gmMap.put(g.getGmId(), g));
        }

        // 3. 填充关联对象
        for (AqiFeedback af : list) {
            if (af.getTelId() != null) af.setSupervisor(supervisorMap.get(af.getTelId()));
            if (af.getProvinceId() != null && af.getProvinceId() > 0) af.setGridProvince(provinceMap.get(af.getProvinceId()));
            if (af.getCityId() != null && af.getCityId() > 0) af.setGridCity(cityMap.get(af.getCityId()));
            if (af.getEstimatedGrade() != null && af.getEstimatedGrade() > 0) af.setAqi(aqiMap.get(af.getEstimatedGrade()));
            if (af.getGmId() != null && af.getGmId() > 0) af.setGridMember(gmMap.get(af.getGmId()));
        }
    }

    @Override
    public ResponseData<List<AqiFeedback>> listAqiFeedbackByTelId(String telId) {
        if (stringUtils.isEmpty(telId)) {
            return ResponseData.error(401, "telId cannot be empty");
        }
        List<AqiFeedback> result = aqiFeedbackMapper.listAqiFeedbackByTelId(telId);
        fillRelatedObjects(result);
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<List<AqiFeedback>> listAqiFeedbackByGmId(Integer gmId) {
        if (gmId == null) {
            return ResponseData.error(401, "gmId cannot be null");
        }
        List<AqiFeedback> result = aqiFeedbackMapper.listAqiFeedbackByGmId(gmId);
        fillRelatedObjects(result);
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<AqiFeedback> saveAqiFeedback(AqiFeedback feedback) {
        if (feedback == null) {
            return ResponseData.error(401, "feedback cannot be null");
        }
        aqiFeedbackMapper.insert(feedback);
        return ResponseData.success(feedback);
    }

    @Override
    public ResponseData<AqiFeedback> getAqiFeedbackById(Integer afId) {
        if (afId == null) {
            return ResponseData.error(401, "afId cannot be null");
        }
        AqiFeedback result = aqiFeedbackMapper.selectById(afId);
        if (result != null) {
            fillRelatedObjects(Collections.singletonList(result));
        }
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<Integer> updateAqiFeedbackAssign(AqiFeedback feedback) {
        feedback.setAssignDate(getCurDate());
        feedback.setAssignTime(getCurTime());
        feedback.setState(1);
        int result = aqiFeedbackMapper.updateAqiFeedbackAssign(feedback);
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<Integer> updateAqiFeedbackState(AqiFeedback feedback) {
        feedback.setState(2);
        int result = aqiFeedbackMapper.updateAqiFeedbackState(feedback);
        return ResponseData.success(result);
    }

    @Override
    public ResponseData<Map<String, Object>> listAqiFeedbackPage(Integer pageNum, Integer pageSize, AqiFeedback feedback) {
        Page<AqiFeedback> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<AqiFeedback> wrapper = new LambdaQueryWrapper<>();

        // 关键修复：只在非零/非空时才加过滤条件
        if (feedback.getTelId() != null && !feedback.getTelId().isEmpty()) {
            wrapper.eq(AqiFeedback::getTelId, feedback.getTelId());
        }
        // provinceId=0 代表"全部"，不过滤
        if (feedback.getProvinceId() != null && feedback.getProvinceId() > 0) {
            wrapper.eq(AqiFeedback::getProvinceId, feedback.getProvinceId());
        }
        // cityId=0 代表"全部"，不过滤
        if (feedback.getCityId() != null && feedback.getCityId() > 0) {
            wrapper.eq(AqiFeedback::getCityId, feedback.getCityId());
        }
        // estimatedGrade=0 代表"全部"，不过滤
        if (feedback.getEstimatedGrade() != null && feedback.getEstimatedGrade() > 0) {
            wrapper.eq(AqiFeedback::getEstimatedGrade, feedback.getEstimatedGrade());
        }
        // state 不为 null 时过滤（null 表示全部）
        if (feedback.getState() != null) {
            wrapper.eq(AqiFeedback::getState, feedback.getState());
        }
        // afDate 不为空时过滤
        if (feedback.getAfDate() != null && !feedback.getAfDate().isEmpty()) {
            wrapper.eq(AqiFeedback::getAfDate, feedback.getAfDate());
        }

        wrapper.orderByDesc(AqiFeedback::getAfDate, AqiFeedback::getAfTime);

        Page<AqiFeedback> result = aqiFeedbackMapper.selectPage(page, wrapper);
        // 批量填充关联对象
        fillRelatedObjects(result.getRecords());

        Map<String, Object> map = new HashMap<>();
        map.put("total", result.getTotal());
        map.put("records", result.getRecords());
        map.put("pages", result.getPages());
        return ResponseData.success(map);
    }
}
