# itool-boot
1. 项目框架 org.cn.itool.boot
   框架源码地址：https://gitee.com/AIxb/itool-boot
2. 运行环境：java17

### Description
web 服务框架，旨在简化web服务开发. ws 支持 pomelo protocol.

### 模块介绍

#### autoconfigure - 自动装配模块
#### cache - 缓存模块
模块入口 cn.org.itool.cache.CacheImportSelector
#### common - 公共模块
模块入口 cn.org.itool.common.CommonImportSelector
#### web - WEB 服务模块
模块入口 cn.org.itool.web.WebImportSelector
#### ws - WebSocket 模块
模块入口 cn.org.itool.ws.WsService
#### sms - 短信 模块
模块入口 cn.org.itool.sms.SmsService


### 1.0.1
1. spring boot 版本升级到 3.2.1
### 1.0.2
1. 新增缓存模块
### 1.0.3
1. 新增短信模块. 接入了云信、阿里云.
2. 新增自动装配模块. 将@ComponentScan 改为 加载bean的配置文件.
### 1.0.4
1. cookie
### 1.0.5
1. 修复ws启动bug
### 1.0.6
1. sms集成腾讯云
2. 对象存储集成阿里云
3. ws/web request 上下文获取userId 统一处理
4. ws 权限验证优化
5. ws 握手成功扩展
### 1.0.7
1. ws 输出时间统一为时间戳
2. 抛出异常统一处理
3. 请求参数统一校验
### 1.0.8
1. ws 后置处理器
### 1.0.9
1. 接入阿里云oss
2. 接入腾讯云cos
### 1.1.0
1. mybatis 模块
2. redis 模块
### 1.1.1
1. demo 完善
### 1.1.2
1. pom 完善
### 1.1.3 *
1. demo 完善
### 1.1.4
1. demo 完善
### 1.1.5
1. 获取ws在线用户

