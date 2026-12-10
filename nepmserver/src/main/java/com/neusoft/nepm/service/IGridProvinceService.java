package com.neusoft.nepm.service;
import com.neusoft.nepm.po.GridProvince;
import com.neusoft.nepm.vo.ResponseData;
import java.util.List;
public interface IGridProvinceService {
    ResponseData<List<GridProvince>> listGridProvinceAll();
}
