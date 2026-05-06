package cn.org.itool.ws.pojo;

import lombok.Data;

import java.util.List;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Data
public class BroadcastByUserIdMessage extends BroadcastMessage {
    private List<String> userIds;
}
