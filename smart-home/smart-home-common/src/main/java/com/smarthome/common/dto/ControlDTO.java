package com.smarthome.common.dto;

import lombok.Data;

@Data
public class ControlDTO {
    private String deviceId;
    private String command;
    private String params;
}
