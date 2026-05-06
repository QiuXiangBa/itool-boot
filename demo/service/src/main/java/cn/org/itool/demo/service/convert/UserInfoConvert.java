package cn.org.itool.demo.service.convert;

import cn.org.itool.demo.dao.po.UserInfo;
import cn.org.itool.demo.service.dto.UserInfoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserInfoConvert {
    UserInfoConvert INSTANCE = Mappers.getMapper(UserInfoConvert.class);

    UserInfoDTO toDTO(UserInfo po);
}
