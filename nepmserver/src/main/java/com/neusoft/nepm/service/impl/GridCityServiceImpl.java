package com.neusoft.nepm.service.impl;
import com.neusoft.nepm.po.GridCity;
import com.neusoft.nepm.mapper.GridCityMapper;
import com.neusoft.nepm.service.IGridCityService;
import com.neusoft.nepm.vo.ResponseData;
import com.neusoft.nepm.utils.StringUtils;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;
@Service
public class GridCityServiceImpl implements IGridCityService {
    @Resource
    private GridCityMapper gridCityMapper;
    @Resource
    private StringUtils stringUtils;
    @Override
    public ResponseData<List<GridCity>> listGridCityByProvinceId(Integer provinceId) {
        if (provinceId == null) {
            return ResponseData.error(401, "provinceId cannot be null");
        }
        List<GridCity> result = gridCityMapper.listGridCityByProvinceId(provinceId);
        return ResponseData.success(result);
    }
}
