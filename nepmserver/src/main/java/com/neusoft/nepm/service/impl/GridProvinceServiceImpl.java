package com.neusoft.nepm.service.impl;
import com.neusoft.nepm.po.GridProvince;
import com.neusoft.nepm.mapper.GridProvinceMapper;
import com.neusoft.nepm.service.IGridProvinceService;
import com.neusoft.nepm.vo.ResponseData;
import com.neusoft.nepm.utils.StringUtils;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;
@Service
public class GridProvinceServiceImpl implements IGridProvinceService {
    @Resource
    private GridProvinceMapper gridProvinceMapper;
    @Resource
    private StringUtils stringUtils;
    @Override
    public ResponseData<List<GridProvince>> listGridProvinceAll() {
        List<GridProvince> result = gridProvinceMapper.selectList(null);
        return ResponseData.success(result);
    }
}
