package cn.org.itool.demo.open.utils;

import cn.org.itool.open.template.OpenSignTemplate;

public class BizSignUtils {
    public static void main(String[] args) {
        String sign = OpenSignTemplate.generateSign("123", "appId=1&signTimestamp=1725526848085");
        System.out.println(sign);
    }
}
