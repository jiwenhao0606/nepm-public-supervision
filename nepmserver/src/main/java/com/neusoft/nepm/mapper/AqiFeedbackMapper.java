package com.neusoft.nepm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.nepm.po.AqiFeedback;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface AqiFeedbackMapper extends BaseMapper<AqiFeedback> {

    @Select("SELECT * FROM aqi_feedback WHERE tel_id = #{telId} ORDER BY af_date DESC, af_time DESC")
    List<AqiFeedback> listAqiFeedbackByTelId(String telId);

    @Select("SELECT * FROM aqi_feedback WHERE gm_id = #{gmId} AND state = 1 ORDER BY af_date DESC, af_time DESC")
    List<AqiFeedback> listAqiFeedbackByGmId(Integer gmId);

    @Select("SELECT af.*, " +
            "s.real_name AS supervisorRealName, " +
            "gp.province_name AS provinceName, " +
            "gc.city_name AS cityName, " +
            "a.aqi_explain AS aqiExplain, a.chinese_explain AS chineseExplain, a.color AS aqiColor " +
            "FROM aqi_feedback af " +
            "LEFT JOIN supervisor s ON af.tel_id = s.tel_id " +
            "LEFT JOIN grid_province gp ON af.province_id = gp.province_id " +
            "LEFT JOIN grid_city gc ON af.city_id = gc.city_id " +
            "LEFT JOIN aqi a ON af.estimated_grade = a.aqi_id " +
            "WHERE af.af_id = #{afId}")
    AqiFeedback getAqiFeedbackById(Integer afId);

    @Update("UPDATE aqi_feedback SET gm_id = #{gmId}, assign_date = #{assignDate}, assign_time = #{assignTime}, state = 1 WHERE af_id = #{afId}")
    int updateAqiFeedbackAssign(AqiFeedback feedback);

    @Update("UPDATE aqi_feedback SET state = #{state} WHERE af_id = #{afId}")
    int updateAqiFeedbackState(AqiFeedback feedback);
}
