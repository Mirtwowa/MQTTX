package com.smarthome.device.mqtt;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smarthome.device.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
public class MqttMessageHandler {

    @Autowired
    private DeviceService deviceService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @ServiceActivator(inputChannel = "mqttInputChannel")
    public void handleMessage(Message<String> message) {
        try {
            String payload = message.getPayload();
            String topic = message.getHeaders().get("mqtt_topic", String.class);

            System.out.println("收到MQTT消息 - Topic: " + topic + ", Payload: " + payload);

            JsonNode jsonNode = objectMapper.readTree(payload);
            String deviceId = jsonNode.has("deviceId") ? jsonNode.get("deviceId").asText() : extractDeviceIdFromTopic(topic);
            String status = jsonNode.has("status") ? jsonNode.get("status").asText() : "online";

            if (deviceId != null && !deviceId.isEmpty()) {
                deviceService.updateDeviceStatus(deviceId, status);
                System.out.println("设备状态更新: " + deviceId + " -> " + status);
            }
        } catch (Exception e) {
            System.err.println("处理MQTT消息失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private String extractDeviceIdFromTopic(String topic) {
        // 从主题中提取设备ID，例如: smartdevice/ac001/status -> ac001
        if (topic != null && topic.startsWith("smartdevice/")) {
            String[] parts = topic.split("/");
            if (parts.length >= 2) {
                return parts[1];
            }
        }
        return null;
    }
}
