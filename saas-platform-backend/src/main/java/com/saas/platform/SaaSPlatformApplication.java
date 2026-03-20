package com.saas.platform;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SaaS应用管理平台对接系统启动类
 */
@SpringBootApplication
@MapperScan("com.saas.platform.mapper")
public class SaaSPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(SaaSPlatformApplication.class, args);
    }
}
