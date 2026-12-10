package com.neusoft.nepm.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.neusoft.nepm.config.AiConfig;
import com.neusoft.nepm.service.IAiAgentService;
import com.neusoft.nepm.vo.ResponseData;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@Service
public class AiAgentServiceImpl implements IAiAgentService {
    @Resource
    private AiConfig aiConfig;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public ResponseData<Map<String, Object>> analyzeAqi(Map<String, Object> request) {
        String information = getString(request, "information");
        if (information.isEmpty()) {
            return ResponseData.error(1001, "现场描述不能为空");
        }
        if (isEmpty(aiConfig.getApiKey()) || isEmpty(aiConfig.getUrl()) || isEmpty(getModelName())) {
            return ResponseData.error(1001, "AI智能体配置不完整");
        }

        try {
            JSONObject body = new JSONObject();
            body.put("model", getModelName());
            body.put("messages", buildMessages(request));
            body.put("temperature", 0.2);
            body.put("max_tokens", 800);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(aiConfig.getApiKey());

            HttpEntity<String> entity = new HttpEntity<>(body.toJSONString(), headers);
            ResponseEntity<String> response = restTemplate.postForEntity(aiConfig.getUrl(), entity, String.class);
            String content = readAssistantContent(response.getBody());
            return ResponseData.success(parseAiResult(content));
        } catch (Exception e) {
            return ResponseData.error(5001, "AI智能体调用失败：" + e.getMessage());
        }
    }

    private JSONArray buildMessages(Map<String, Object> request) {
        JSONArray messages = new JSONArray();

        JSONObject system = new JSONObject();
        system.put("role", "system");
        system.put("content", "你是环保公众监督系统的AQI反馈智能体。请根据公众现场描述判断空气质量等级，并生成可提交的反馈内容。必须只返回JSON，不要返回Markdown。");
        messages.add(system);

        JSONObject user = new JSONObject();
        user.put("role", "user");
        user.put("content", buildPrompt(request));
        messages.add(user);

        return messages;
    }

    private String buildPrompt(Map<String, Object> request) {
        String address = getString(request, "address");
        String information = getString(request, "information");
        String selectedAqiId = getString(request, "selectedAqiId");
        String selectedAqiName = getString(request, "selectedAqiName");

        return "AQI等级：1=优，2=良，3=轻度污染，4=中度污染，5=重度污染，6=严重污染。\n"
                + "当前页面选择的AQI：" + selectedAqiId + " " + selectedAqiName + "\n"
                + "地点：" + address + "\n"
                + "公众现场描述：" + information + "\n"
                + "请返回JSON，字段如下：\n"
                + "{\n"
                + "  \"suggestedAqiId\": 1到6的整数,\n"
                + "  \"suggestedAqiName\": \"优/良/轻度污染/中度污染/重度污染/严重污染\",\n"
                + "  \"feedbackText\": \"适合提交到环保系统的反馈内容，120字以内\",\n"
                + "  \"answer\": \"给监督员看的简短分析，说明建议等级和原因，180字以内\"\n"
                + "}";
    }

    private String readAssistantContent(String responseBody) {
        JSONObject root = JSON.parseObject(responseBody);
        JSONArray choices = root.getJSONArray("choices");
        if (choices == null || choices.isEmpty()) {
            JSONObject error = root.getJSONObject("error");
            if (error != null) {
                throw new IllegalStateException(error.getString("message"));
            }
            throw new IllegalStateException("AI没有返回可用内容");
        }

        JSONObject message = choices.getJSONObject(0).getJSONObject("message");
        if (message == null) {
            throw new IllegalStateException("AI返回格式异常");
        }
        return message.getString("content");
    }

    private Map<String, Object> parseAiResult(String content) {
        Map<String, Object> result = new HashMap<>();
        result.put("answer", content);

        String jsonText = extractJson(content);
        if (jsonText == null) {
            return result;
        }

        try {
            JSONObject json = JSON.parseObject(jsonText);
            Integer suggestedAqiId = json.getInteger("suggestedAqiId");
            if (suggestedAqiId != null && suggestedAqiId >= 1 && suggestedAqiId <= 6) {
                result.put("suggestedAqiId", suggestedAqiId);
            }
            putIfNotEmpty(result, "suggestedAqiName", json.getString("suggestedAqiName"));
            putIfNotEmpty(result, "feedbackText", json.getString("feedbackText"));
            putIfNotEmpty(result, "answer", json.getString("answer"));
        } catch (Exception ignored) {
            result.put("answer", content);
        }

        return result;
    }

    private String extractJson(String content) {
        if (content == null) {
            return null;
        }
        int start = content.indexOf('{');
        int end = content.lastIndexOf('}');
        if (start < 0 || end <= start) {
            return null;
        }
        return content.substring(start, end + 1);
    }

    private void putIfNotEmpty(Map<String, Object> result, String key, String value) {
        if (!isEmpty(value)) {
            result.put(key, value);
        }
    }

    private String getModelName() {
        if (!isEmpty(aiConfig.getModelName())) {
            return aiConfig.getModelName();
        }
        return aiConfig.getResourceId();
    }

    private String getString(Map<String, Object> map, String key) {
        if (map == null || map.get(key) == null) {
            return "";
        }
        return map.get(key).toString().trim();
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
