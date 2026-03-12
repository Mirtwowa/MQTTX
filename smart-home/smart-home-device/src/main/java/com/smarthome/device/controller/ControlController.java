package com.smarthome.device.controller;

import com.smarthome.common.dto.ControlDTO;
import com.smarthome.common.entity.ControlRecord;
import com.smarthome.common.vo.Result;
import com.smarthome.device.service.ControlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/control")
@CrossOrigin
public class ControlController {

    @Autowired
    private ControlService controlService;

    @PostMapping("/send")
    public Result<ControlRecord> sendCommand(@RequestBody ControlDTO dto) {
        ControlRecord record = controlService.sendCommand(dto);
        return Result.success(record);
    }

    @GetMapping("/status/{recordId}")
    public Result<ControlRecord> getCommandStatus(@PathVariable Long recordId) {
        ControlRecord record = controlService.getCommandStatus(recordId);
        return Result.success(record);
    }

    @GetMapping("/history/{deviceId}")
    public Result<List<ControlRecord>> getControlHistory(@PathVariable String deviceId) {
        List<ControlRecord> history = controlService.getControlHistory(deviceId);
        return Result.success(history);
    }
}
