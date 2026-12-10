package com.neusoft.nepm.service;
import com.neusoft.nepm.po.Aqi;
import com.neusoft.nepm.vo.ResponseData;
import java.util.List;
public interface IAqiService {
    ResponseData<List<Aqi>> listAqiAll();
}
