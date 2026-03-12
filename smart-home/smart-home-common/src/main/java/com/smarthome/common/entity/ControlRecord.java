package com.smarthome.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("control_record")
public class ControlRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String deviceId;
    private String command;
    private String params;
    private String status;
    private String result;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
