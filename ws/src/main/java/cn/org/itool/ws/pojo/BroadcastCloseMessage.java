package cn.org.itool.ws.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Data
public class BroadcastCloseMessage implements Serializable {

    private Set<String> wsIds;
}
