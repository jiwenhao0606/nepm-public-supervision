package com.neusoft.nepm.service;

import com.neusoft.nepm.vo.ResponseData;

import java.util.Map;

public interface IAiAgentService {
    ResponseData<Map<String, Object>> analyzeAqi(Map<String, Object> request);
}
