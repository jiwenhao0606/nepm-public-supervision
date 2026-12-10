package com.neusoft.nepm.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("aqi")
@ApiModel("空气质量指数级别")
public class Aqi implements Serializable {

    @TableId(value = "aqi_id", type = IdType.AUTO)
    @ApiModelProperty("空气质量指数级别编号")
    private Integer aqiId;

    @ApiModelProperty("空气质量指数级别汉字表述")
    private String chineseExplain;

    @ApiModelProperty("空气质量指数级别描述")
    private String aqiExplain;

    @ApiModelProperty("表示颜色")
    private String color;

    @ApiModelProperty("对健康影响情况")
    private String healthImpact;

    @ApiModelProperty("建议采取的措施")
    private String takeSteps;

    @ApiModelProperty("二氧化硫浓度最小限值")
    private Integer so2Min;

    @ApiModelProperty("二氧化硫浓度最大限值")
    private Integer so2Max;

    @ApiModelProperty("一氧化碳浓度最小限值")
    private Integer coMin;

    @ApiModelProperty("一氧化碳浓度最大限值")
    private Integer coMax;

    @ApiModelProperty("悬浮颗粒物浓度最小限值")
    private Integer spmMin;

    @ApiModelProperty("悬浮颗粒物浓度最大限值")
    private Integer spmMax;

    @ApiModelProperty("备注")
    private String remarks;
}
