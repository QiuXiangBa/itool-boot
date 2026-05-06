package cn.org.itool.demo.open.controller;

import cn.org.itool.common.resp.Out;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/health/status")
    public String health() {
        return "200";
    }

    @GetMapping("/api/home/hello")
    public Out<String> home() {
        return Out.success("hi, ");
    }
}
