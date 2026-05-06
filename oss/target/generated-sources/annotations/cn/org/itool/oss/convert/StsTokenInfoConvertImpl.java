package cn.org.itool.oss.convert;

import cn.org.itool.oss.po.StsTokenInfo;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-29T11:39:38+0800",
    comments = "version: 1.5.3.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class StsTokenInfoConvertImpl implements StsTokenInfoConvert {

    @Override
    public StsTokenInfo toPO(String accessKeyId, String accessKeySecret, String securityToken, Long expiration) {
        if ( accessKeyId == null && accessKeySecret == null && securityToken == null && expiration == null ) {
            return null;
        }

        StsTokenInfo stsTokenInfo = new StsTokenInfo();

        stsTokenInfo.setAccessKeyId( accessKeyId );
        stsTokenInfo.setAccessKeySecret( accessKeySecret );
        stsTokenInfo.setSecurityToken( securityToken );
        stsTokenInfo.setExpiration( expiration );

        return stsTokenInfo;
    }
}
