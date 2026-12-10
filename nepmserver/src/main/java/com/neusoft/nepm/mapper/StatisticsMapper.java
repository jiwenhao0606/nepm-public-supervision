package com.neusoft.nepm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.nepm.po.Statistics;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

public interface StatisticsMapper extends BaseMapper<Statistics> {

    @Select("SELECT * FROM statistics WHERE id = #{id}")
    Statistics getStatisticsById(Integer id);

    @Select("SELECT s.aqi_id AS aqiId, a.aqi_explain AS aqiExplain, COUNT(*) AS total " +
            "FROM statistics s LEFT JOIN aqi a ON s.aqi_id = a.aqi_id " +
            "GROUP BY s.aqi_id, a.aqi_explain ORDER BY s.aqi_id")
    List<Map<String, Object>> listAqiDistributeTotalStatis();

    @Select("SELECT confirm_date AS month, COUNT(*) AS total FROM statistics GROUP BY confirm_date ORDER BY confirm_date")
    List<Map<String, Object>> listAqiTrendTotalStatis();

    @Select("SELECT gp.province_id AS provinceId, gp.province_abbr AS provinceAbbr, gp.province_name AS provinceName, " +
            "SUM(CASE WHEN s.aqi_id <= 2 THEN 1 ELSE 0 END) AS goodCount, " +
            "COUNT(*) AS total, " +
            "SUM(CASE WHEN s.aqi_id > 2 THEN 1 ELSE 0 END) AS aqiTotal, " +
            "SUM(s.so2_value) AS so2Total, SUM(s.co_value) AS coTotal, SUM(s.spm_value) AS spmTotal " +
            "FROM statistics s " +
            "JOIN grid_province gp ON s.province_id = gp.province_id " +
            "GROUP BY gp.province_id, gp.province_abbr, gp.province_name")
    List<Map<String, Object>> listProvinceItemTotalStatis();

    @Select("SELECT COUNT(*) FROM statistics")
    Long getAqiCount();

    @Select("SELECT COUNT(*) FROM statistics WHERE aqi_id <= 2")
    Long getAqiGoodCount();

    @Select("SELECT COUNT(DISTINCT province_id) FROM statistics")
    Long getProvinceCoverage();

    @Select("SELECT COUNT(DISTINCT city_id) FROM statistics")
    Long getCityCoverage();
}
