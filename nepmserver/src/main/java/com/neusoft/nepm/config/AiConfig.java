package com.neusoft.nepm.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
// 对应yml里 ai.doubao 前缀
@ConfigurationProperties(prefix = "ai.doubao")
public class AiConfig {
    // 和yml配置字段一一对应
    private String apiKey;
    private String resourceId;
    private String url;
    private String modelName;

    // 必须生成get/set方法，否则读不到配置！
    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }
}
