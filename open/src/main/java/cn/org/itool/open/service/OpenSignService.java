package cn.org.itool.open.service;

import cn.org.itool.common.constent.CodeEnum;
import cn.org.itool.common.exception.BizException;

public interface OpenSignService {

    /**
     * 应用密钥
     * @param appId 应用id
     * @return 应用密钥
     */
    default String signSecret(String appId){
        throw new BizException(CodeEnum.BEAN_METHOD_IS_NULL);
    }

    /**
     * 签名已使用
     * @param sign 签名
     * @param signExpirationTime 签名过期时间，单位:ms
     * @return true-已使用
     */
    default boolean signUsed(String sign, Long signExpirationTime){
        throw new BizException(CodeEnum.BEAN_METHOD_IS_NULL);
    }
}
