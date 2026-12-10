package com.neusoft.nepm.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("grid_member")
@ApiModel("网格员")
public class GridMember implements Serializable {

    @TableId(value = "gm_id", type = IdType.AUTO)
    @ApiModelProperty("网格员编号")
    private Integer gmId;

    @TableField("gm_name")
    @ApiModelProperty("网格员名称")
    private String gmName;

    @JsonProperty("gmCode")
    @JsonAlias({"code", "gmCode"})
    @TableField("gm_code")
    @ApiModelProperty("网格员登录编码")
    private String gmCode;

    @JsonProperty("password")
    @TableField("password")
    @ApiModelProperty("登录密码")
    private String password;

    @TableField("province_id")
    @ApiModelProperty("省编号")
    private Integer provinceId;

    @TableField("city_id")
    @ApiModelProperty("市编号")
    private Integer cityId;

    @TableField("tel")
    @ApiModelProperty("联系电话")
    private String tel;

    @TableField("state")
    @ApiModelProperty("状态: 0:工作状态; 1:非工作状态; 2:其它")
    private Integer state;

    @TableField("remarks")
    @ApiModelProperty("备注")
    private String remarks;
}
