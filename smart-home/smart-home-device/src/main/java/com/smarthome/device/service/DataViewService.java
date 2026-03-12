package com.smarthome.device.service;

import com.smarthome.common.entity.Device;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DataViewService {

    @Autowired
    private DeviceService deviceService;

    private final Map<String, Integer> washerProgressCache = new HashMap<>();

    public List<Device> getAllDevices() {
        return deviceService.getAllDevices();
    }

    public Device getDeviceById(String deviceId) {
        return deviceService.getDeviceByDeviceId(deviceId);
    }

    public Map<String, List<Long>> getUsageLast7Days() {
        Map<String, List<Long>> result = new LinkedHashMap<>();
        
        List<Integer> categories = new ArrayList<>();
        List<Long> acData = new ArrayList<>();
        List<Long> frData = new ArrayList<>();
        List<Long> waData = new ArrayList<>();
        List<Long> liData = new ArrayList<>();
        
        Calendar cal = Calendar.getInstance();
        for (int i = 6; i >= 0; i--) {
            cal = Calendar.getInstance();
            cal.add(Calendar.DAY_OF_MONTH, -i);
            categories.add(cal.get(Calendar.DAY_OF_MONTH));
            
            acData.add((long) (Math.random() * 8 + 2));
            frData.add(24L);
            waData.add((long) (Math.random() * 3 + 1));
            liData.add((long) (Math.random() * 10 + 4));
        }
        
        List<Long> catLong = new ArrayList<>();
        for (Integer c : categories) {
            catLong.add(c.longValue());
        }
        result.put("categories", catLong);
        result.put("ac001", acData);
        result.put("fr001", frData);
        result.put("wa001", waData);
        result.put("li001", liData);
        
        return result;
    }

    public Map<String, Double> getEnergyRatio() {
        Map<String, Double> result = new HashMap<>();
        result.put("ac001", 35.5);
        result.put("fr001", 25.0);
        result.put("wa001", 30.0);
        result.put("li001", 9.5);
        return result;
    }

    public int getWasherProgress(String deviceId) {
        return washerProgressCache.computeIfAbsent(deviceId, k -> (int) (Math.random() * 100));
    }

    public void updateWasherProgress(String deviceId, int progress) {
        washerProgressCache.put(deviceId, progress);
    }
}
