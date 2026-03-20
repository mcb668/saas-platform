package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 带宽包服务详情表
 */
@Data
@TableName("saas_bandwidth_service")
public class SaasBandwidthService {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 关联saas_bandwidth_package.id */
    private Long packageId;

    /** 服务包编码 */
    private String packagecode;

    /** BOSS订单ID */
    private String bossorderid;

    /** 状态 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;
}
