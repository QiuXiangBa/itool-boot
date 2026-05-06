package cn.org.itool.ws.framework.ws.command.impl;

import cn.org.itool.ws.framework.annotation.CommandMapping;
import cn.org.itool.ws.framework.annotation.Handler;
import cn.org.itool.ws.framework.ws.command.CommandHandlerMethodRegistry;
import cn.org.itool.ws.framework.ws.command.po.HandlerMethod;
import io.netty.channel.Channel;
import jakarta.annotation.PostConstruct;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.core.annotation.AnnotatedElementUtils;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author 祥霸
 * @since 1.0.0
 */
@Log4j2
public class RestControllerRegistry implements ApplicationContextAware, CommandHandlerMethodRegistry {

    private ApplicationContext applicationContext;

    // 路径到处理方法的映射表
    private final Map<String, HandlerMethod> handlerMethodMap = new ConcurrentHashMap<>();

    @PostConstruct
    public void initHandler() {
        // 获取所有 Bean 名称
        String[] beanNames = applicationContext.getBeanNamesForType(Object.class);
        for (String beanName : beanNames) {
            registerHandlerBean(beanName);
        }
    }

    private void registerHandlerBean(String beanName) {
        // 获取 Bean 类型
        Class<?> beanType = null;
        try {
            beanType = applicationContext.getType(beanName);
        } catch (Throwable ex) {
            log.error("无法解析 Bean 类型: {}", beanName, ex);
            return;
        }

        // 检查是否标注了 @RestController
        if (Objects.nonNull(beanType) && AnnotatedElementUtils.hasAnnotation(beanType, Handler.class)) {
            // 遍历类中的所有方法
            Class<?> finalBeanType = beanType;
            Arrays.stream(finalBeanType.getDeclaredMethods()).forEach(method -> {
                // 检查方法是否标注了 @PostMapping
                CommandMapping postMapping = AnnotatedElementUtils.findMergedAnnotation(method, CommandMapping.class);
                if (postMapping != null) {
                    // 获取 @PostMapping 的路径
                    String[] paths = postMapping.value();
                    for (String path : paths) {
                        Parameter[] parameters = method.getParameters();

                        if (parameters.length == 0) {
                            HandlerMethod handlerMethod = new HandlerMethod(applicationContext, beanName, method, null);
                            handlerMethodMap.put(path, handlerMethod);
                        } else if (parameters.length == 1) {
                            HandlerMethod handlerMethod = new HandlerMethod(applicationContext, beanName, method, parameters);
                            handlerMethodMap.put(path, handlerMethod);
                        } else {
                            int i = parameters.length;
                            for (Parameter parameter : parameters) {
                                // 检查参数是否与当前对象属于同一类
                                if (parameter.getType() == Channel.class) {
                                    i --;
                                }
                            }
                            HandlerMethod handlerMethod = new HandlerMethod(applicationContext, beanName, method, parameters);
                            if(Objects.nonNull(handlerMethodMap.put(path, handlerMethod))) {
                                throw new IllegalArgumentException(String.format("command 重复 %s", path));
                            }
                            if(i > 1) {
                                throw new IllegalArgumentException(String.format("%s handler method %s 不能多于一个参数", beanName, method.getName()));
                            }

                        }
                        log.info("注册处理方法: [{} {}] -> {}.{}", "WS & POST", path, finalBeanType.getSimpleName(), method.getName());
                    }
                }
            });
        }
    }

    // 根据路径查找处理方法
    public HandlerMethod getHandler(String path) {
        return handlerMethodMap.get(path);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }

    @Override
    public Parameter[] getMethodArg(String command) {
        if (handlerMethodMap.containsKey(command)) {
            return handlerMethodMap.get(command).getMethodArg();
        } else {
            return null;
        }

    }

    @Override
    public Method getMethod(String command) {
        if (handlerMethodMap.containsKey(command)) {
            return handlerMethodMap.get(command).getMethod();
        } else {
            return null;
        }
    }


    @Override
    public Object getServiceInstance(String command) {
        if (handlerMethodMap.containsKey(command)) {
            HandlerMethod handlerMethod = handlerMethodMap.get(command);
            return handlerMethod.createWithResolvedBean().getServiceInstance();
        } else {
            return null;
        }
    }
}

