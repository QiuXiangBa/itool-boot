package cn.org.itool.demo.ws.vo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Data
public class HelloVO {

    @NotNull(message = "date is null")
    private Date date;

    private String msg;
}
