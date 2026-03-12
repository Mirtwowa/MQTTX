package com.smarthome.device.controller;

import com.smarthome.common.entity.Device;
import com.smarthome.common.vo.Result;
import com.smarthome.device.service.DataViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dataview")
@CrossOrigin
public class DataViewController {

    @Autowired
    private DataViewService dataViewService;

    @GetMapping("/devices")
    public Result<List<Device>> getAllDevices() {
        return Result.success(dataViewService.getAllDevices());
    }

    @GetMapping("/device/{deviceId}")
    public Result<Device> getDevice(@PathVariable String deviceId) {
        return Result.success(dataViewService.getDeviceById(deviceId));
    }

    @GetMapping("/usage/last7days")
    public Result<Map<String, List<Long>>> getUsageLast7Days() {
        return Result.success(dataViewService.getUsageLast7Days());
    }

    @GetMapping("/energy/ratio")
    public Result<Map<String, Double>> getEnergyRatio() {
        return Result.success(dataViewService.getEnergyRatio());
    }

    @GetMapping("/washer/progress/{deviceId}")
    public Result<Integer> getWasherProgress(@PathVariable String deviceId) {
        return Result.success(dataViewService.getWasherProgress(deviceId));
    }
}
