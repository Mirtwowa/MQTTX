# 智能家居系统 - 快速启动指南

## 环境要求

- JDK 17+
- MySQL 8.0+
- Maven 3.6+

## 数据库初始化

```bash
mysql -u root -p < smart-home/init.sql
```

## 启动步骤

1. 修改数据库配置（`smart-home/smart-home-device/src/main/resources/application.yml`）：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/smart_home?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: 你的密码
  data:
    mongodb:
      uri: mongodb://localhost:27017/smart_home_logs
  mqtt:
    url: tcp://broker.emqx.io:1883
    client-id: mqttx_038658e4
```

2. 编译并启动应用：
```bash
cd smart-home
mvn clean install
cd smart-home-device
mvn spring-boot:run
```

3. 访问控制面板：
```
http://localhost:8080/index.html
```

## API 接口说明

### 设备相关接口

1. **获取所有设备列表**
```
GET http://localhost:8080/api/device/list
```

2. **获取单个设备信息**
```
GET http://localhost:8080/api/device/{deviceId}
```

3. **更新设备状态**
```
PUT http://localhost:8080/api/device/{deviceId}/status?status=online
```

### 控制相关接口

1. **发送控制指令**
```
POST http://localhost:8080/api/control/send
Content-Type: application/json

{
  "deviceId": "ac001",
  "command": "power",
  "params": "on"
}
```

2. **获取控制记录**
```
GET http://localhost:8080/api/control/history/{deviceId}
```

### 数据视图接口

1. **获取近7天使用时长统计**
```
GET http://localhost:8080/api/dataview/usage/last7days
```

2. **获取能耗占比**
```
GET http://localhost:8080/api/dataview/energy/ratio
```

## MQTT 主题说明

### 订阅主题（入站）
- `smartdevice/#` - 订阅所有设备消息

### 发布主题（出站）
- `smarthome/response` - 默认响应主题
- `smartdevice/{deviceId}` - 发送给指定设备的指令

## 设备列表

| 设备ID | 设备名称 | 设备类型 | 品牌 |
|--------|---------|---------|------|
| ac001  | 客厅空调 | 空调     | 格力 |
| fr001  | 厨房冰箱 | 冰箱     | 海尔 |
| wa001  | 阳台洗衣机| 洗衣机  | 美的 |
| li001  | 客厅灯光 | 灯光     | 欧普 |

## 功能说明

1. **设备状态监控** - 实时显示4个设备的在线/离线状态
2. **设备控制** - 支持空调、冰箱、洗衣机、灯光的控制操作
3. **数据统计** - 展示近7天使用时长和能耗占比
4. **控制记录** - 显示最近的控制指令和执行状态

## 注意事项

1. 应用启动30秒后，所有设备会自动模拟上线
2. MQTT broker 使用公共测试地址 `broker.emqx.io`
3. 控制指令会立即返回成功状态，实际执行通过 MQTT 发送
4. 数据统计使用模拟数据，实际使用时需要对接真实的能耗计量
