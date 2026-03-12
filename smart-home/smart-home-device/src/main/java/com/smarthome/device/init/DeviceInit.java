package com.smarthome.device.init;

import com.smarthome.device.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DeviceInit implements CommandLineRunner {

    @Autowired
    private DeviceService deviceService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("初始化设备状态...");

        // 延迟30秒后让所有设备上线
        new Thread(() -> {
            try {
                Thread.sleep(30000);
                System.out.println("模拟设备上线...");
                deviceService.updateDeviceStatus("ac001", "online");
                deviceService.updateDeviceStatus("fr001", "online");
                deviceService.updateDeviceStatus("wa001", "online");
                deviceService.updateDeviceStatus("li001", "online");
                System.out.println("所有设备已上线");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
