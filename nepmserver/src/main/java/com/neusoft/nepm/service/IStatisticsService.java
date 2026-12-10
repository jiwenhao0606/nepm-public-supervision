package com.neusoft.nepm.service;
import com.neusoft.nepm.po.Statistics;
import com.neusoft.nepm.vo.ResponseData;
import java.util.List;
import java.util.Map;
public interface IStatisticsService {
    ResponseData<Integer> saveStatistics(Statistics statistics);
    ResponseData<Statistics> getStatisticsById(Integer id);
    ResponseData<Map<String,Object>> listStatisticsPage(Integer pageNum, Integer pageSize, Statistics statistics);
    ResponseData<List<Map<String,Object>>> listProvinceItemTotalStatis();
    ResponseData<Long> getAqiCount();
    ResponseData<Long> getAqiGoodCount();
    ResponseData<Long> getProvinceCoverage();
    ResponseData<Long> getCityCoverage();
    ResponseData<List<Map<String,Object>>> listAqiTrendTotalStatis();
    ResponseData<List<Map<String,Object>>> listAqiDistributeTotalStatis();
}
