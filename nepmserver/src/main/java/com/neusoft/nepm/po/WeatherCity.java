package com.neusoft.nepm.po;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("城市天气数据")
public class WeatherCity {

    @ApiModelProperty("城市名称")
    private String cityName;

    @ApiModelProperty("所属省份")
    private String provinceName;

    @ApiModelProperty("当前温度(°C)")
    private Integer temperature;

    @ApiModelProperty("最高温度(°C)")
    private Integer highTemp;

    @ApiModelProperty("最低温度(°C)")
    private Integer lowTemp;

    @ApiModelProperty("体感温度(°C)")
    private Integer feelsLike;

    @ApiModelProperty("湿度(%)")
    private Integer humidity;

    @ApiModelProperty("风速(级)")
    private Double windSpeed;

    @ApiModelProperty("风向")
    private String windDirection;

    @ApiModelProperty("天气状况(晴/多云/雨等)")
    private String weatherCondition;

    @ApiModelProperty("天气图标标识")
    private String weatherIcon;

    @ApiModelProperty("空气质量指数")
    private Integer aqi;

    @ApiModelProperty("AQI等级(优/良/轻度污染等)")
    private String aqiLevel;

    @ApiModelProperty("PM2.5浓度")
    private Integer pm25;

    @ApiModelProperty("PM10浓度")
    private Integer pm10;

    @ApiModelProperty("更新时间")
    private String updateTime;
}
