package cn.org.itool.oss.convert;

import cn.org.itool.oss.po.StsTokenInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface StsTokenInfoConvert {

    StsTokenInfoConvert INSTANCE = Mappers.getMapper(StsTokenInfoConvert.class);

    StsTokenInfo toPO(String accessKeyId, String accessKeySecret, String securityToken, Long expiration);
}
