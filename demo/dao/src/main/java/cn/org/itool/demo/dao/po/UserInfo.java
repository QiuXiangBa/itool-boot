package cn.org.itool.demo.dao.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 用户信息
 */
@Data
@TableName(value = "user_info")
public class UserInfo {
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField(value = "account")
    private String account;

    @TableField(value = "user_id")
    private String userId;

    @TableField(value = "user_token")
    private String userToken;
}