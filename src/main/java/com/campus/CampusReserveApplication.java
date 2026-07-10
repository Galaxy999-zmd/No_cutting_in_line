package com.campus;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@MapperScan("com.campus.mapper")
public class CampusReserveApplication {
    public static void main(String[] args) {
        SpringApplication.run(CampusReserveApplication.class, args);
    }

    /**
     * 全局 Jackson 配置：支持前端 snake_case 字段自动映射到后端 camelCase
     * 例如前端传 service_name → 后端 CampusService.serviceName 可接收
     */
    @Bean
    public Jackson2ObjectMapperBuilderCustomizer jacksonCustomizer() {
        return builder -> builder.propertyNamingStrategy(
            com.fasterxml.jackson.databind.PropertyNamingStrategies.SNAKE_CASE
        );
    }
}
