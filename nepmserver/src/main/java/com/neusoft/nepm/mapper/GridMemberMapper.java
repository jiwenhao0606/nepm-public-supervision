package com.neusoft.nepm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.nepm.po.GridMember;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface GridMemberMapper extends BaseMapper<GridMember> {

    @Select("SELECT * FROM grid_member WHERE gm_code = #{gmCode} AND password = #{password}")
    GridMember getGridMemberByCodeByPass(GridMember gridMember);

    @Select("SELECT * FROM grid_member WHERE province_id = #{provinceId} AND state = 0")
    List<GridMember> listGridMemberByProvinceId(Integer provinceId);
}
