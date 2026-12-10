package com.neusoft.nepm.service.impl;

import com.neusoft.nepm.mapper.SupervisorMapper;
import com.neusoft.nepm.po.Supervisor;
import com.neusoft.nepm.service.ISupervisorService;
import com.neusoft.nepm.utils.StringUtils;
import com.neusoft.nepm.vo.ResponseData;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 公众监督员Service实现类
 */
@Service
public class SupervisorServiceImpl implements ISupervisorService {

    @Resource
    private SupervisorMapper mapper;
    @Resource
    private StringUtils stringUtils;
    /**
     * 根据手机号和密码获取公众监督员信息
     * 登录操作
     * @param supervisor
     * @return
     */
    @Override
    public ResponseData<Supervisor> getSupervisorByIdByPass(Supervisor supervisor) {
        ResponseData<Supervisor> data = new ResponseData<>();
        //校验信息
        if(supervisor==null){
            //数据异常
            data.setCode(1001);
            data.setMessage("参数异常");
            return  data;
        }
        //supervisor!=null
        //验证手机==null 或者 手机号格式不正确
        if(stringUtils.isEmpty(supervisor.getTelId())||!stringUtils.isRealPhone(supervisor.getTelId())){
            //数据异常
            data.setCode(1001);
            data.setMessage("手机号格式不正确");
            return  data;
        }
        //密码为空 或者 密码格式不正确
        if(stringUtils.isEmpty(supervisor.getPassword())|| !stringUtils.isrealPassword(supervisor.getPassword())){
            data.setCode(1001);
            data.setMessage("密码格式不正确");
            return  data;
        }
        //数据库查询
        Supervisor supervisorData = mapper.getSupervisorByIdByPass(supervisor);
        if(supervisorData==null){
            data.setCode(2001);
            data.setMessage("手机号或密码不正确");
            return  data;
        }
        //返回正确数据
        data.setCode(200);
        data.setMessage("success");
        data.setResult(supervisorData);
        return data;
    }

    /**
     * 根据手机号查询公众监督员信息
     * @param supervisor
     * @return
     */
    @Override
    public ResponseData<Supervisor> getSupervisorById(Supervisor supervisor) {
        ResponseData<Supervisor> data = new ResponseData<>();
        //校验信息
        if(supervisor==null){
            data.setCode(1001);
            data.setMessage("参数异常");
            return data;
        }
        //验证手机号是否为空或格式不正确
        if(stringUtils.isEmpty(supervisor.getTelId())||!stringUtils.isRealPhone(supervisor.getTelId())){
            data.setCode(1001);
            data.setMessage("手机号格式不正确");
            return data;
        }
        //数据库查询
        Supervisor supervisorData = mapper.getSupervisorById(supervisor);
        data.setCode(200);
        data.setMessage("success");
        data.setResult(supervisorData);  //如果不存在返回null，存在返回对象
        return data;
    }

    /**
     * 新增公众监督员
     * @param supervisor
     * @return
     */
    @Override
    public ResponseData<Integer> saveSupervisor(Supervisor supervisor) {
        ResponseData<Integer> data = new ResponseData<>();
        //校验信息
        if(supervisor==null){
            data.setCode(1001);
            data.setMessage("参数异常");
            return data;
        }
        //验证手机号
        if(stringUtils.isEmpty(supervisor.getTelId())||!stringUtils.isRealPhone(supervisor.getTelId())){
            data.setCode(1001);
            data.setMessage("手机号格式不正确");
            return data;
        }
        //验证密码
        if(stringUtils.isEmpty(supervisor.getPassword())||!stringUtils.isrealPassword(supervisor.getPassword())){
            data.setCode(1001);
            data.setMessage("密码格式不正确");
            return data;
        }
        //验证真实姓名
        if(stringUtils.isEmpty(supervisor.getRealName())){
            data.setCode(1001);
            data.setMessage("真实姓名不能为空");
            return data;
        }
        //插入数据
        int result = mapper.insert(supervisor);
        data.setCode(200);
        data.setMessage("success");
        data.setResult(result);
        return data;
    }
}