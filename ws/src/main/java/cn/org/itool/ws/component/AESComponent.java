/*
 * AESUtil.java
 * Copyright 2021 Qunhe Tech, all rights reserved.
 * Qunhe PROPRIETARY/CONFIDENTIAL, any form of usage is subject to approval.
 */

package cn.org.itool.ws.component;

import cn.org.itool.common.utils.AESUtil;
import cn.org.itool.ws.framework.config.WsProperties;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Component
public class AESComponent {

    @Resource
    private WsProperties wsProperties;

    /**
     * 使用默认密钥加密
     * @param sSrc 加密内容
     * @return str
     */
    public String encrypt(String sSrc) throws Exception {
        return AESUtil.encrypt(sSrc, wsProperties.getAesKey());
    }

    /**
     * 使用默认密钥解密
     * @param sSrc 加密内容
     * @return str
     */
    public String decrypt(String sSrc) throws Exception {
        return AESUtil.decrypt(sSrc, wsProperties.getAesKey());
    }
}
