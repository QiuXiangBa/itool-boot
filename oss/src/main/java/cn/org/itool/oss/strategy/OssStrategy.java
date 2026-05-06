package cn.org.itool.oss.strategy;

import cn.org.itool.common.constent.CodeEnum;
import cn.org.itool.common.exception.BizException;
import cn.org.itool.oss.constant.OssEnginEnums;
import cn.org.itool.oss.po.StsTokenInfo;

public interface OssStrategy {

    OssEnginEnums engin();

    String upload(String base64, String objectName);

    String upload(byte[] bytes, String objectName);

    default StsTokenInfo ossStsTokenPut(String dir){
        throw new BizException(CodeEnum.BEAN_METHOD_IS_NULL);
    }

    default StsTokenInfo ossStsTokenPutFull(String path){
        throw new BizException(CodeEnum.BEAN_METHOD_IS_NULL);
    }
}
