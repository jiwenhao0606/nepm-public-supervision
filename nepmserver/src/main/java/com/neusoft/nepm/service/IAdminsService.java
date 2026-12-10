package com.neusoft.nepm.service;

import com.neusoft.nepm.po.Admins;
import com.neusoft.nepm.vo.ResponseData;

public interface IAdminsService {
    ResponseData<Admins> getAdminsByCodeByPass(Admins admins);
}
