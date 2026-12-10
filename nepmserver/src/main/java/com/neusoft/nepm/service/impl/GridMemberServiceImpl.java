package com.neusoft.nepm.service.impl;
import com.neusoft.nepm.po.GridMember;
import com.neusoft.nepm.mapper.GridMemberMapper;
import com.neusoft.nepm.service.IGridMemberService;
import com.neusoft.nepm.vo.ResponseData;
import com.neusoft.nepm.utils.StringUtils;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;
@Service
public class GridMemberServiceImpl implements IGridMemberService {
    @Resource
    private GridMemberMapper gridMemberMapper;
    @Resource
    private StringUtils stringUtils;
    @Override
    public ResponseData<GridMember> getGridMemberByCodeByPass(GridMember gridMember) {
        if (gridMember == null) {
            return ResponseData.error(401, "gridMember cannot be null");
        }
        if (stringUtils.isEmpty(gridMember.getGmCode())) {
            return ResponseData.error(401, "gmCode cannot be empty");
        }
        if (stringUtils.isEmpty(gridMember.getPassword())) {
            return ResponseData.error(401, "password cannot be empty");
        }
        GridMember result = gridMemberMapper.getGridMemberByCodeByPass(gridMember);
        return ResponseData.success(result);
    }
    @Override
    public ResponseData<List<GridMember>> listGridMemberByProvinceId(Integer provinceId) {
        if (provinceId == null) {
            return ResponseData.error(401, "provinceId cannot be null");
        }
        List<GridMember> result = gridMemberMapper.listGridMemberByProvinceId(provinceId);
        return ResponseData.success(result);
    }
}
