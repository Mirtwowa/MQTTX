package com.smarthome.device.controller;

import com.smarthome.common.dto.DeviceDTO;
import com.smarthome.common.entity.Device;
import com.smarthome.common.vo.Result;
import com.smarthome.device.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/device")
@CrossOrigin
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @PostMapping("/add")
    public Result<Device> addDevice(@RequestBody DeviceDTO dto) {
        Device device = deviceService.addDevice(dto);
        return Result.success(device);
    }

    @GetMapping("/list")
    public Result<List<Device>> getAllDevices() {
        List<Device> devices = deviceService.getAllDevices();
        return Result.success(devices);
    }

    @GetMapping("/{deviceId}")
    public Result<Device> getDevice(@PathVariable String deviceId) {
        Device device = deviceService.getDeviceByDeviceId(deviceId);
        if (device == null) {
            return Result.error("设备不存在");
        }
        return Result.success(device);
    }

    @PutMapping("/{deviceId}/status")
    public Result<Void> updateStatus(@PathVariable String deviceId, @RequestParam(value = "status") String status) {
        deviceService.updateDeviceStatus(deviceId, status);
        return Result.success();
    }
}
