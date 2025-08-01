package com.project.schoolFoodShare;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication(scanBasePackages = "com.project.*")
@ComponentScan("com.project")
@MapperScan("com.**.mapper")
public class SchoolFoodShareApplication {

    public static void main(String[] args) {
        SpringApplication.run(SchoolFoodShareApplication.class, args);
    }

}
