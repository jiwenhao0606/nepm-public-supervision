package com.neusoft.nepm;

import com.neusoft.nepm.config.AiConfig;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@EnableConfigurationProperties(AiConfig.class)
@SpringBootApplication
@MapperScan("com.neusoft.nepm.mapper")
public class NepmserverApplication {

    public static void main(String[] args) {
        SpringApplication.run(NepmserverApplication.class, args);
    }

}
