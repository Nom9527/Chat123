package com.fw.biz;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.fw"})
@MapperScan(value = "com.fw.**.dao")
@Slf4j
public class BizApplication implements ApplicationRunner {

    public static void main(String[] args) {
        SpringApplication.run(BizApplication.class, args);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
    }
}