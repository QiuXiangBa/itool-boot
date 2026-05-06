# 环境
``
java17、spring-boot 3.1.0、netty 4.1.90.Final
``
# ws 支持协议
``
biz、pomelo
``
## biz 协议
```
i-tool.ws.protocol:0
```
## pomelo 协议
```
i-tool.ws.protocol:1
```
### pomelo 协议
```json
{
    "route":"gate.mainHandler.entry",
    "msg":{
        "topic":"enter",
        "data":{"serverType":"meta"}
    }
}
```
### biz 协议
```json
{
  "type":"4", 
  "body":{
    "type":"0",
    "route":"/home",
    "body": "hello"
  }
}
```
