package com.smarthome.device.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.smarthome.common.dto.ControlDTO;
import com.smarthome.common.entity.ControlRecord;
import com.smarthome.common.entity.Device;
import com.smarthome.common.mapper.ControlRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ControlService extends ServiceImpl<ControlRecordMapper, ControlRecord> {

    @Autowired
    private DeviceService deviceService;

    @Autowired
    private MqttPublishService mqttPublishService;

    private final Map<String, ControlRecord> pendingCommands = new ConcurrentHashMap<>();

    public ControlRecord sendCommand(ControlDTO dto) {
        Device device = deviceService.getDeviceByDeviceId(dto.getDeviceId());
        if (device == null) {
            throw new RuntimeException("设备不存在: " + dto.getDeviceId());
        }

        ControlRecord record = new ControlRecord();
        record.setDeviceId(dto.getDeviceId());
        record.setCommand(dto.getCommand());
        record.setParams(dto.getParams());
        record.setStatus("success");
        record.setResult("指令已发送");
        record.setCreateTime(LocalDateTime.now());
        record.setUpdateTime(LocalDateTime.now());
        save(record);

        Map<String, Object> message = new HashMap<>();
        message.put("recordId", record.getId());
        message.put("deviceId", dto.getDeviceId());
        message.put("command", dto.getCommand());
        message.put("params", dto.getParams());

        mqttPublishService.publishToDevice(dto.getDeviceId(), message);

        return record;
    }

    public void updateCommandStatus(Long recordId, String status, String result) {
        ControlRecord record = getById(recordId);
        if (record != null) {
            record.setStatus(status);
            record.setResult(result);
            record.setUpdateTime(LocalDateTime.now());
            updateById(record);
            pendingCommands.remove(record.getDeviceId() + "_" + recordId);
        }
    }

    public List<ControlRecord> getControlHistory(String deviceId) {
        return list(new LambdaQueryWrapper<ControlRecord>()
            .eq(ControlRecord::getDeviceId, deviceId)
            .orderByDesc(ControlRecord::getCreateTime)
            .last("LIMIT 50"));
    }

    public ControlRecord getCommandStatus(Long recordId) {
        return getById(recordId);
    }
}
