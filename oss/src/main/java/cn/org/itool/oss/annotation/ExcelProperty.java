package cn.org.itool.oss.annotation;

import java.lang.annotation.*;

/**
 * @author jipengfei
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface ExcelProperty {

    /**
     * 表头
     */
    String value();

    /**
     * 匿名
     */
    String alias();

    /**
     * column
     */
    int column() default 0;
}
