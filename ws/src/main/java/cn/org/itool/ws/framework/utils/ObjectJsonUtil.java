package cn.org.itool.ws.framework.utils;

import cn.hutool.core.util.StrUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import lombok.extern.log4j.Log4j2;

import java.util.Collection;

/**
 * json 转换
 * @author 祥霸
 * @since 1.0.0
 */
@Log4j2
public class ObjectJsonUtil {
    private static final ObjectMapper objectMapper = JsonMapper.builder().build();

    static {
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    public static <E, T extends Collection> T fromJson(String json, Class<T> collectonType, Class<E> clazz) {
        if (StrUtil.isEmpty(json)) {
            return null;
        }
        try {
            return objectMapper.readValue(json, TypeFactory.defaultInstance().constructCollectionType(collectonType, clazz));
        } catch (Exception e) {
            log.error("反序列化失败", e);
        }
        return null;
    }

    public static  <T> T fromJson(String json, Class<T> clazz) {
        if (StrUtil.isEmpty(json)) {
            return null;
        }
        try {
            return objectMapper.readValue(json, clazz);
        } catch (Exception e) {
            log.error("反序列化失败", e);
        }
        return null;
    }

    public static  <T> T fromJson(String json, TypeReference<T> type) {
        if (StrUtil.isEmpty(json)) {
            return null;
        }
        try {
            return objectMapper.readValue(json, type);
        } catch (Exception e) {
            log.error("反序列化失败", e);
        }
        return null;
    }

    public static String toJson(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
        return null;
    }
}
