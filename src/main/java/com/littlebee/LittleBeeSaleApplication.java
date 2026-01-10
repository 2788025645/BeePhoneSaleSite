package com.littlebee;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.littlebee.mapper")
public class LittleBeeSaleApplication {

    public static void main(String[] args) {
        SpringApplication.run(LittleBeeSaleApplication.class, args);
    }
}
