package cn.org.itool.oss.utils;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.org.itool.oss.annotation.ExcelProperty;

import java.io.File;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ExcelUtils {

    public static void main(String[] args) {
        File file = new File("C:\\work\\FunTown\\ss\\ss.xls");
    }

    public static <T> List<T> read(File file, int sheetIndex, Class<T> clazz){
        ExcelReader reader = ExcelUtil.getReader(file, sheetIndex);
        List<Map<String,Object>> readAllMap = reader.readAll();
        reader.close();
        return toList(readAllMap, clazz);
    }

    public static <T> List<T> toList(List<Map<String, Object>> data, Class<T> clazz) {
        // 获取匿名
        Map<String, String>  aliasMap = getAliasMap(clazz);
        JSONArray array = new JSONArray();
        for (Map<String, Object> stringObjectMap : data) {
            JSONObject object = new JSONObject();
            for (Map.Entry<String, Object> entry : stringObjectMap.entrySet()) {
                String key = entry.getKey();
                String alias = aliasMap.get(key);

                Object objV = entry.getValue();
                if(Objects.isNull(objV)) {
                    objV = "";
                }
                object.set(StrUtil.isNotBlank(alias)?alias:key, objV);
            }
            array.add(object);
        }

        return JSONUtil.toList(array, clazz);
    }



    private static Map<String, String> getAliasMap(Class<?> clazz) {
        Map<String, String> aliasMap = new HashMap<>();
        // 获取类中声明的所有属性
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            ExcelProperty excelProperty = field.getAnnotation(ExcelProperty.class);
            // TODO: 处理属性注解
            aliasMap.put(excelProperty.value(), excelProperty.alias());
        }
        return aliasMap;
    }

    private static Map<String, Integer> getAliasColumn(Class<?> clazz) {
        Map<String, Integer> aliasMap = new HashMap<>();
        // 获取类中声明的所有属性
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            ExcelProperty excelProperty = field.getAnnotation(ExcelProperty.class);
            // TODO: 处理属性注解
            aliasMap.put(excelProperty.alias(), excelProperty.column());
        }
        return aliasMap;
    }
}
