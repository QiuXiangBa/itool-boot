package cn.org.itool.demo.ws;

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
public class WsDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(WsDemoApplication.class, args);
    }
}