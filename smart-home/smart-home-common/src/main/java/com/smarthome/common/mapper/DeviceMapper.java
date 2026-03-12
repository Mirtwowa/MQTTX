package com.smarthome.common.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.common.entity.Device;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DeviceMapper extends BaseMapper<Device> {
}
