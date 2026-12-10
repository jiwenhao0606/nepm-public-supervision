package com.neusoft.nepm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.nepm.po.Admins;
import org.apache.ibatis.annotations.Select;

public interface AdminsMapper extends BaseMapper<Admins> {

    @Select("SELECT * FROM admins WHERE admin_code = #{adminCode} AND password = #{password}")
    Admins getAdminsByCodeByPass(Admins admins);
}
