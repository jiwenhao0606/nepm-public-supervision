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
@TableName("aqi_feedback")
@ApiModel("空气质量公众监督反馈信息")
public class AqiFeedback implements Serializable {

    @TableId(value = "af_id", type = IdType.AUTO)
    @ApiModelProperty("反馈信息编号")
    private Integer afId;

    @ApiModelProperty("公众监督员编号（手机号码）")
    private String telId;

    @ApiModelProperty("省区域编号")
    private Integer provinceId;

    @ApiModelProperty("市区域编号")
    private Integer cityId;

    @ApiModelProperty("详细地址")
    private String address;

    @ApiModelProperty("反馈信息描述")
    private String information;

    @ApiModelProperty("预估等级")
    private Integer estimatedGrade;

    @ApiModelProperty("反馈日期")
    private String afDate;

    @ApiModelProperty("反馈时间")
    private String afTime;

    @ApiModelProperty("指派网格员编号")
    private Integer gmId;

    @ApiModelProperty("指派日期")
    private String assignDate;

    @ApiModelProperty("指派时间")
    private String assignTime;

    @ApiModelProperty("信息状态: 0未指派 1已指派 2已确认")
    private Integer state;

    @ApiModelProperty("备注")
    private String remarks;

    // ===================== 关联对象（非数据库字段）=====================

    @TableField(exist = false)
    @ApiModelProperty("公众监督员信息（关联 supervisor 表）")
    private Supervisor supervisor;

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
}
