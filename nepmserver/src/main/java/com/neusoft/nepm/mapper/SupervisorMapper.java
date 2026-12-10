package com.neusoft.nepm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.nepm.po.Supervisor;
import org.apache.ibatis.annotations.Select;

public interface SupervisorMapper extends BaseMapper<Supervisor> {
    /***neps工程使用*****/
    // 公众监督员登录功能
    @Select("select * from supervisor where tel_id = #{telId} and password = #{password}")
    public Supervisor getSupervisorByIdByPass(Supervisor supervisor);

    // 根据手机号查询公众监督员
    @Select("SELECT * FROM supervisor WHERE tel_id = #{telId}")
    Supervisor getSupervisorById(Supervisor supervisor);
}
