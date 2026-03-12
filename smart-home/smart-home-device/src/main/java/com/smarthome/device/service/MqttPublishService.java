package com.smarthome.device.service;

import com.alibaba.fastjson2.JSON;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.mqtt.support.MqttHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class MqttPublishService {

    @Autowired
    private MessageChannel mqttOutputChannel;

    public void publishToDevice(String deviceId, Map<String, Object> message) {
        String topic = "smart/home/device/" + deviceId;
        String payload = JSON.toJSONString(message);
        
        Message<String> mqttMessage = MessageBuilder
            .withPayload(payload)
            .setHeader(MqttHeaders.TOPIC, topic)
            .build();
        
        mqttOutputChannel.send(mqttMessage);
        System.out.println("发送MQTT消息到 " + topic + ": " + payload);
    }

    public void publish(String topic, String message) {
        Message<String> mqttMessage = MessageBuilder
            .withPayload(message)
            .setHeader(MqttHeaders.TOPIC, topic)
            .build();
        
        mqttOutputChannel.send(mqttMessage);
        System.out.println("发送MQTT消息到 " + topic + ": " + message);
    }
}
