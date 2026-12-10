package com.neusoft.nepm.service.impl;
import com.neusoft.nepm.po.Aqi;
import com.neusoft.nepm.mapper.AqiMapper;
import com.neusoft.nepm.service.IAqiService;
import com.neusoft.nepm.vo.ResponseData;
import com.neusoft.nepm.utils.StringUtils;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;
@Service
public class AqiServiceImpl implements IAqiService {
    @Resource
    private AqiMapper aqiMapper;
    @Resource
    private StringUtils stringUtils;
    @Override
    public ResponseData<List<Aqi>> listAqiAll() {
        List<Aqi> result = aqiMapper.selectList(null);
        return ResponseData.success(result);
    }
}
