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
@TableName("admins")
@ApiModel("系统管理员")
public class Admins implements Serializable {

    @TableId(value = "admin_id", type = IdType.AUTO)
    @ApiModelProperty("系统管理员编号")
    private Integer adminId;

    @JsonProperty("adminCode")
    @JsonAlias({"code", "adminCode"})
    @ApiModelProperty("系统管理员登录编码")
    private String adminCode;

    @ApiModelProperty("系统管理员登录密码")
    private String password;

    @ApiModelProperty("备注")
    private String remarks;
}
