package com.neusoft.nepm.utils;

import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

/**
 * 字符串的工具类
 * @Component ： spring  工具类实例化
 * @@Configuration ： 配置类
 * @SpringBootApplication
 *
 */
@Component
public class StringUtils {

    //判断字符串是否为空
    public boolean isEmpty(String str){
        if(str==null||str.trim().length()==0){
            return true;
        }
        return false;
    }
    //判断手机号是否合法
    //正则表达式
    public boolean isRealPhone(String phone){
        String regex="^1[3456789]\\d{9}$";
        if(Pattern.matches(regex,phone)){
            return true;
        }
        return  false;
    }

    //判断密码是否合法
    public boolean isrealPassword(String password){
        //英文+数字 长度范围6-12
        String regex="^[A-Za-z0-9]{3,12}$";
        if(Pattern.matches(regex,password)){
            return true;
        }
        return  false;
    }
}
