package com.neusoft.nepm.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("grid_province")
@ApiModel("网格覆盖省区域")
public class GridProvince implements Serializable {

    @TableId(value = "province_id", type = IdType.AUTO)
    @ApiModelProperty("省区域编号")
    private Integer provinceId;

    @ApiModelProperty("省区域名称")
    private String provinceName;

    @ApiModelProperty("省区域简称")
    private String provinceAbbr;

    @ApiModelProperty("备注")
    private String remarks;
}
