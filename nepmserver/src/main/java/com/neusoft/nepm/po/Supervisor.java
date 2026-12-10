package com.neusoft.nepm.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("supervisor")
public class Supervisor implements Serializable {
    private static final long serialVersionUID = -6796164174236304748L;
    private String telId;
    private String password;
    private String realName;
    private String birthday;
    private Integer sex;
    private String remarks;
}