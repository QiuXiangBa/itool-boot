package cn.org.itool.ws.pojo;

import cn.org.itool.ws.framework.netty.message.BizWsMessage;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Data
public class BroadcastMessage implements Serializable {

    private String groupName;

    private BizWsMessage body;

    private List<String> includeUserIds;

    private List<String> ignoreUserIds;
}
