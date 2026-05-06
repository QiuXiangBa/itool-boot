package cn.org.itool.demo.web;

import cn.org.itool.demo.service.ServiceDemoImportSelector;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@Import({
        ServiceDemoImportSelector.class
})
@MapperScan(basePackages = {
        "cn.org.itool.demo.dao.mapper"
})
@SpringBootApplication
public class WebDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebDemoApplication.class, args);
    }
}
