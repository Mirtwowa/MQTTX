package com.smarthome.device.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.smarthome.common.dto.DeviceDTO;
import com.smarthome.common.entity.Device;
import com.smarthome.common.mapper.DeviceMapper;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeviceService extends ServiceImpl<DeviceMapper, Device> {

    public Device addDevice(DeviceDTO dto) {
        Device device = new Device();
        device.setDeviceId(generateDeviceId(dto.getDeviceType()));
        device.setSnCode(dto.getSnCode());
        device.setDeviceType(dto.getDeviceType());
        device.setBrand(dto.getBrand());
        device.setName(dto.getName());
        device.setStatus("offline");
        device.setCreateTime(LocalDateTime.now());
        device.setUpdateTime(LocalDateTime.now());
        save(device);
        return device;
    }

    public List<Device> getAllDevices() {
        return list();
    }

    public Device getDeviceByDeviceId(String deviceId) {
        return getOne(new LambdaQueryWrapper<Device>().eq(Device::getDeviceId, deviceId));
    }

    public void updateDeviceStatus(String deviceId, String status) {
        Device device = getDeviceByDeviceId(deviceId);
        if (device != null) {
            device.setStatus(status);
            device.setUpdateTime(LocalDateTime.now());
            updateById(device);
        }
    }

    private String generateDeviceId(String deviceType) {
        String prefix = switch (deviceType) {
            case "空调" -> "ac";
            case "冰箱" -> "fr";
            case "洗衣机" -> "wa";
            case "灯光" -> "li";
            default -> "de";
        };
        long count = count(new LambdaQueryWrapper<Device>().likeRight(Device::getDeviceId, prefix)) + 1;
        return String.format("%s%03d", prefix, count);
    }
}
