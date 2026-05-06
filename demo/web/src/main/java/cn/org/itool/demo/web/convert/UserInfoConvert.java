package cn.org.itool.demo.web.convert;

import cn.org.itool.demo.service.dto.UserInfoDTO;
import cn.org.itool.demo.web.vo.UserInfoVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserInfoConvert {

    UserInfoConvert INSTANCE = Mappers.getMapper(UserInfoConvert.class);

    UserInfoVO toVO(UserInfoDTO dto);

}
