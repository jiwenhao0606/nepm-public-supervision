package com.neusoft.nepm.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("statistics")
@ApiModel("统计信息")
public class Statistics implements Serializable {

    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty("统计信息编号")
    private Integer id;

    @ApiModelProperty("省区域编号")
    private Integer provinceId;

    @ApiModelProperty("市区域编号")
    private Integer cityId;

    @ApiModelProperty("详细地址")
    private String address;

    @ApiModelProperty("二氧化硫浓度值")
    private Integer so2Value;

    @ApiModelProperty("二氧化硫指数级别")
    private Integer so2Level;

    @ApiModelProperty("一氧化碳浓度值")
    private Integer coValue;

    @ApiModelProperty("一氧化碳指数级别")
    private Integer coLevel;

    @ApiModelProperty("悬浮颗粒物浓度值")
    private Integer spmValue;

    @ApiModelProperty("PM2.5指数级别")
    private Integer spmLevel;

    @ApiModelProperty("空气质量指数级别")
    private Integer aqiId;

    @ApiModelProperty("确认日期")
    private String confirmDate;

    @ApiModelProperty("确认时间")
    private String confirmTime;

    @ApiModelProperty("网格员编号")
    private Integer gmId;

    @ApiModelProperty("反馈者编号（手机号）")
    private String fdId;

    @ApiModelProperty("反馈信息描述")
    private String information;

    @ApiModelProperty("备注")
    private String remarks;

    // ===================== 关联对象（非数据库字段）=====================

    @TableField(exist = false)
    @ApiModelProperty("省区域信息（关联 grid_province 表）")
    private GridProvince gridProvince;

    @TableField(exist = false)
    @ApiModelProperty("市区域信息（关联 grid_city 表）")
    private GridCity gridCity;

    @TableField(exist = false)
    @ApiModelProperty("AQI等级信息（关联 aqi 表）")
    private Aqi aqi;

    @TableField(exist = false)
    @ApiModelProperty("网格员信息（关联 grid_member 表）")
    private GridMember gridMember;

    @TableField(exist = false)
    @ApiModelProperty("公众监督员信息（关联 supervisor 表，fdId 关联）")
    private Supervisor supervisor;
}
