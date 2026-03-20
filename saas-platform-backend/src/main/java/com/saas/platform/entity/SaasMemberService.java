package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 成员业务服务表
 */
@Data
@TableName("saas_member_service")
public class SaasMemberService {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 关联saas_member_business.id */
    private Long memberId;

    /** 操作类型 */
    private Integer opttype;

    /** 服务编码 */
    private String code;

    /** 开始时间 */
    private Long begintime;

    /** 结束时间 */
    private Long endtime;

    /** 状态 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;
}
