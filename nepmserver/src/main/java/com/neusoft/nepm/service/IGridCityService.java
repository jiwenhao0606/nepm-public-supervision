package com.neusoft.nepm.service;
import com.neusoft.nepm.po.GridCity;
import com.neusoft.nepm.vo.ResponseData;
import java.util.List;
public interface IGridCityService {
    ResponseData<List<GridCity>> listGridCityByProvinceId(Integer provinceId);
}
