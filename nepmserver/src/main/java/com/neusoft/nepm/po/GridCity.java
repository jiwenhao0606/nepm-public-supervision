package com.neusoft.nepm.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("grid_city")
@ApiModel("网格覆盖市区域")
public class GridCity implements Serializable {

    @TableId(value = "city_id", type = IdType.AUTO)
    @ApiModelProperty("市区域编号")
    private Integer cityId;

    @ApiModelProperty("市区域名称")
    private String cityName;

    @ApiModelProperty("所属省区域编号")
    private Integer provinceId;

    @ApiModelProperty("备注")
    private String remarks;
}
