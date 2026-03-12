package com.smarthome.common.dto;

import lombok.Data;

@Data
public class DeviceDTO {
    private String deviceId;
    private String snCode;
    private String deviceType;
    private String brand;
    private String name;
}
