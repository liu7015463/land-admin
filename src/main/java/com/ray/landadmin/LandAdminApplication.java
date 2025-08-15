package com.ray.landadmin;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan(value = "com.ray.landadmin.module.*.dao", annotationClass = Mapper.class)
@SpringBootApplication
public class LandAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(LandAdminApplication.class, args);
    }

}
