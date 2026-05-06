/*
 * WapLoginInterceptor.java
 * Copyright 2021 Qunhe Tech, all rights reserved.
 * Qunhe PROPRIETARY/CONFIDENTIAL, any form of usage is subject to approval.
 */

package cn.org.itool.open.interceptor;

import cn.org.itool.common.constent.CodeEnum;
import cn.org.itool.common.resp.Out;
import cn.org.itool.open.config.OpenProperties;
import cn.org.itool.open.template.OpenSignTemplate;
import com.alibaba.fastjson2.JSON;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.*;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Log4j2
public class WapSignInterceptor extends TrackableOpenInterceptor {

    @Resource
    private OpenSignTemplate openSignTemplate;

    @Resource
    private OpenProperties openProperties;

    @Override
    public boolean doPreHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 签名校验
        long currentTime = System.currentTimeMillis();


        // get appId
        String appId = request.getParameter(openProperties.getAppIdName());

        // app is null
        if(StringUtils.isBlank(appId)){
            this.appIdIsNull(response);
            return false;
        }

        // get timestamp
        String timestamp = request.getParameter(openProperties.getSignTimestampName());

        // timestamp is null
        if(StringUtils.isBlank(timestamp)){
            this.signTimeIsNull(response);
            return false;
        }

        // get sign
        String sign = request.getHeader(openProperties.getHeadSignName());

        // sign is error
        if(StringUtils.isBlank(sign)){
            this.signError(response);
            return false;
        }

        // 签名过期
        if (currentTime - Long.parseLong(timestamp) >= openProperties.getSignExpirationTime()) {
            this.signError(response);
            return false;
        }

        // 签名已使用
        if(openSignTemplate.signUsed(sign, openProperties.getSignExpirationTime())){
            this.signError(response);
            return false;
        }

        // 获取密钥
        String signSecret = openSignTemplate.signSecret(appId);
        if(StringUtils.isBlank(signSecret)){
            this.signSecretIsNull(response);
            return false;
        }

        // 获取签名内容
        Map<String, String[]> parameterMap = request.getParameterMap();
        Set<String> parameterKeySet = parameterMap.keySet();

        // 正序排序
        List<String> sortedParameterKeys = new ArrayList<>(parameterKeySet);
        Collections.sort(sortedParameterKeys);
        StringBuilder sb = new StringBuilder();
        int size = sortedParameterKeys.size();
        for (int i = 0; i < size; i++) {
            String parameterKey = sortedParameterKeys.get(i);
            // 参数值处理
            String[] val = parameterMap.get(parameterKey);
            List<String> sortedValues = Arrays.asList(val);
            Collections.sort(sortedValues);
            sb.append(parameterKey).append("=").append(String.join(",", sortedValues));
            if(i == size - 1){
                continue;
            }
            sb.append("&");
        }

        // 签名错误
        if(!OpenSignTemplate.validateSign(signSecret, sb.toString(), sign)){
            this.signError(response);
            return false;
        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView){

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex){

    }

    protected void appIdIsNull(HttpServletResponse response){

        try {
            response.setContentType("application/json; charset=utf-8");
            response.getWriter().print(JSON.toJSONString(Out.build(CodeEnum.PARAMS_BAD.code(), "appId is null")));
        } catch (IOException e) {
            log.error(e);
        }
    }

    protected void signTimeIsNull(HttpServletResponse response){

        try {
            response.setContentType("application/json; charset=utf-8");
            response.getWriter().print(JSON.toJSONString(Out.build(CodeEnum.PARAMS_BAD.code(), "signTime is null")));
        } catch (IOException e) {
            log.error(e);
        }
    }

    protected void signSecretIsNull(HttpServletResponse response){

        try {
            response.setContentType("application/json; charset=utf-8");
            response.getWriter().print(JSON.toJSONString(Out.build(CodeEnum.PARAMS_BAD.code(), "signSecret is null")));
        } catch (IOException e) {
            log.error(e);
        }
    }

    protected void signError(HttpServletResponse response){

        try {
            response.setContentType("application/json; charset=utf-8");
            response.getWriter().print(JSON.toJSONString(Out.build(CodeEnum.PARAMS_BAD.code(), "sign error")));
        } catch (IOException e) {
            log.error(e);
        }
    }


}

