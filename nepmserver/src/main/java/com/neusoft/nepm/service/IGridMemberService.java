package com.neusoft.nepm.service;
import com.neusoft.nepm.po.GridMember;
import com.neusoft.nepm.vo.ResponseData;
import java.util.List;
public interface IGridMemberService {
    ResponseData<GridMember> getGridMemberByCodeByPass(GridMember gridMember);
    ResponseData<List<GridMember>> listGridMemberByProvinceId(Integer provinceId);
}
