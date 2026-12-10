package com.neusoft.nepm.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("响应数据")
public class ResponseData<T> {
    /**
     * 200 业务逻辑成功
     * 1001 参数错误
     * 2001 数据库数据异常
     */
    @ApiModelProperty("响应状态码")
    private Integer code;

    @ApiModelProperty("响应信息")
    private String message;

    @ApiModelProperty("响应数据")
    private T result;

    public static <T> ResponseData<T> success(T result) {
        ResponseData<T> rd = new ResponseData<>();
        rd.setCode(200);
        rd.setMessage("success");
        rd.setResult(result);
        return rd;
    }

    public static <T> ResponseData<T> error(int code, String message) {
        ResponseData<T> rd = new ResponseData<>();
        rd.setCode(code);
        rd.setMessage(message);
        return rd;
    }
}
