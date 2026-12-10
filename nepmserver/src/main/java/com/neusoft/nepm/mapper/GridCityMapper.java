package com.neusoft.nepm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.nepm.po.GridCity;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface GridCityMapper extends BaseMapper<GridCity> {

    @Select("SELECT * FROM grid_city WHERE province_id = #{provinceId}")
    List<GridCity> listGridCityByProvinceId(Integer provinceId);
}
