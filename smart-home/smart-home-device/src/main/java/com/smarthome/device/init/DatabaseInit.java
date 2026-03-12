package com.smarthome.device.init;

import com.smarthome.common.entity.Device;
import com.smarthome.device.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DatabaseInit implements CommandLineRunner {

    @Autowired
    private DeviceService deviceService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("检查设备数据...");

        // 检查设备是否存在，不存在则初始化
        if (deviceService.getDeviceByDeviceId("ac001") == null) {
            System.out.println("初始化设备数据...");
            initDevices();
        } else {
            System.out.println("设备数据已存在，跳过初始化");
        }
    }

    private void initDevices() {
        Device ac = new Device();
        ac.setDeviceId("ac001");
        ac.setSnCode("SN-AC001-2024");
        ac.setDeviceType("空调");
        ac.setBrand("格力");
        ac.setName("客厅空调");
        ac.setStatus("offline");
        ac.setCreateTime(LocalDateTime.now());
        ac.setUpdateTime(LocalDateTime.now());
        deviceService.save(ac);

        Device fr = new Device();
        fr.setDeviceId("fr001");
        fr.setSnCode("SN-FR001-2024");
        fr.setDeviceType("冰箱");
        fr.setBrand("海尔");
        fr.setName("厨房冰箱");
        fr.setStatus("offline");
        fr.setCreateTime(LocalDateTime.now());
        fr.setUpdateTime(LocalDateTime.now());
        deviceService.save(fr);

        Device wa = new Device();
        wa.setDeviceId("wa001");
        wa.setSnCode("SN-WA001-2024");
        wa.setDeviceType("洗衣机");
        wa.setBrand("美的");
        wa.setName("阳台洗衣机");
        wa.setStatus("offline");
        wa.setCreateTime(LocalDateTime.now());
        wa.setUpdateTime(LocalDateTime.now());
        deviceService.save(wa);

        Device li = new Device();
        li.setDeviceId("li001");
        li.setSnCode("SN-LI001-2024");
        li.setDeviceType("灯光");
        li.setBrand("欧普");
        li.setName("客厅灯光");
        li.setStatus("offline");
        li.setCreateTime(LocalDateTime.now());
        li.setUpdateTime(LocalDateTime.now());
        deviceService.save(li);

        System.out.println("设备初始化完成: ac001, fr001, wa001, li001");
    }
}
