package com.neusoft.nepm.service;

import com.neusoft.nepm.po.Supervisor;
import com.neusoft.nepm.vo.ResponseData;

public interface ISupervisorService {
    //公众监督员登录操作
    public ResponseData<Supervisor> getSupervisorByIdByPass(Supervisor supervisor);

    //根据手机号查询公众监督员
    public ResponseData<Supervisor> getSupervisorById(Supervisor supervisor);

    //新增公众监督员
    public ResponseData<Integer> saveSupervisor(Supervisor supervisor);

}
