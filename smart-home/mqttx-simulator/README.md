/**
 * MQTTX 设备模拟器配置
 * 
 * 使用方法：
 * 1. 下载并安装 MQTTX: https://mqttx.app/
 * 2. 创建4个新的MQTT连接，分别模拟4个家电设备
 * 3. 按照下方配置设置每个连接的参数
 * 
 * 连接配置：
 * - Broker地址: tcp://localhost:1883
 * - 用户名: (空)
 * - 密码: (空)
 * 
 * 4个设备订阅主题：
 * - 空调 (ac001): 订阅主题 smart/home/device/ac001
 * - 冰箱 (fr001): 订阅主题 smart/home/device/fr001
 * - 洗衣机 (wa001): 订阅主题 smart/home/device/wa001
 * - 灯光 (li001): 订阅主题 smart/home/device/li001
 * 
 * 设备发布主题（用于上报状态）：
 * - smart/home/device/ac001
 * - smart/home/device/fr001
 * - smart/home/device/wa001
 * - smart/home/device/li001
 */

/**
 * 模拟空调 (ac001) 接收到的指令格式示例：
 * {"command":"power","params":"on","recordId":1,"deviceId":"ac001"}
 * {"command":"temperature","params":"25","recordId":2,"deviceId":"ac001"}
 * {"command":"mode","params":"cool","recordId":3,"deviceId":"ac001"}
 * 
 * 模拟空调回复格式：
 * {"deviceId":"ac001","recordId":1,"status":"success","result":"空调已开机"}
 */

// 空调状态模拟
const acStatus = {
    power: 'off',
    temperature: 24,
    mode: 'cool',
    fan: 'auto'
};

// 冰箱状态模拟
const frStatus = {
    power: 'off',
    mode: 'normal',
    temperature: 4
};

// 洗衣机状态模拟
const waStatus = {
    power: 'off',
    running: false,
    progress: 0,
    mode: 'standard'
};

// 灯光状态模拟
const liStatus = {
    power: 'off',
    brightness: 50,
    color: 'warm'
};

// 处理收到的指令并生成回复
function processCommand(deviceId, command, params, recordId) {
    let result = '';
    
    switch(deviceId) {
        case 'ac001':
            if (command === 'power') {
                acStatus.power = params;
                result = `空调已${params === 'on' ? '开机' : '关机'}`;
            } else if (command === 'temperature') {
                acStatus.temperature = parseInt(params);
                result = `温度已设置为${params}度`;
            } else if (command === 'mode') {
                acStatus.mode = params;
                const modeName = {cool: '制冷', heat: '制热', auto: '自动'}[params] || params;
                result = `模式已切换到${modeName}`;
            } else if (command === 'fan') {
                acStatus.fan = params;
                result = `风速已设置为${params}`;
            }
            break;
            
        case 'fr001':
            if (command === 'power') {
                frStatus.power = params;
                result = `冰箱已${params === 'on' ? '开机' : '关机'}`;
            } else if (command === 'mode') {
                frStatus.mode = params;
                const modeName = {normal: '常温', freeze: '冷冻', cool: '冷藏'}[params] || params;
                result = `模式已切换到${modeName}`;
            }
            break;
            
        case 'wa001':
            if (command === 'power') {
                waStatus.power = params;
                result = `洗衣机已${params === 'on' ? '开机' : '关机'}`;
            } else if (command === 'start') {
                waStatus.running = true;
                waStatus.progress = 0;
                result = '洗衣程序已启动';
            } else if (command === 'stop') {
                waStatus.running = false;
                result = '洗衣程序已停止';
            } else if (command === 'mode') {
                waStatus.mode = params;
                const modeName = {standard: '标准洗', quick: '快洗'}[params] || params;
                result = `模式已设置为${modeName}`;
            }
            break;
            
        case 'li001':
            if (command === 'power') {
                liStatus.power = params;
                result = `灯光已${params === 'on' ? '开启' : '关闭'}`;
            } else if (command === 'brightness') {
                liStatus.brightness = parseInt(params);
                result = `亮度已设置为${params}%`;
            } else if (command === 'color') {
                liStatus.color = params;
                const colorName = {warm: '暖光', cool: '冷光'}[params] || params;
                result = `灯光颜色已设置为${colorName}`;
            }
            break;
    }
    
    return {
        deviceId: deviceId,
        recordId: recordId,
        status: 'success',
        result: result
    };
}
