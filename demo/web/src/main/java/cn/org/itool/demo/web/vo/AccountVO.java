package cn.org.itool.demo.web.vo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AccountVO {

    @NotBlank(message = "account is null")
    private String account;

    @NotBlank(message = "pwd is null")
    private String pwd;
}
