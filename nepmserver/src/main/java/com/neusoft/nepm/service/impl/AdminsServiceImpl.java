package com.neusoft.nepm.service.impl;

import com.neusoft.nepm.mapper.AdminsMapper;
import com.neusoft.nepm.po.Admins;
import com.neusoft.nepm.service.IAdminsService;
import com.neusoft.nepm.utils.StringUtils;
import com.neusoft.nepm.vo.ResponseData;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class AdminsServiceImpl implements IAdminsService {

    @Resource
    private AdminsMapper adminsMapper;

    @Resource
    private StringUtils stringUtils;

    @Override
    public ResponseData<Admins> getAdminsByCodeByPass(Admins admins) {
        if (admins == null) {
            return ResponseData.error(1001, "参数异常");
        }
        if (stringUtils.isEmpty(admins.getAdminCode())) {
            return ResponseData.error(1001, "登录编码不能为空");
        }
        if (stringUtils.isEmpty(admins.getPassword())) {
            return ResponseData.error(1001, "密码不能为空");
        }
        Admins result = adminsMapper.getAdminsByCodeByPass(admins);
        if (result == null) {
            return ResponseData.error(2001, "登录编码或密码不正确");
        }
        return ResponseData.success(result);
    }
}
