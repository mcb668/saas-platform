package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 成员业务状态变更详情表
 */
@Data
@TableName("saas_member_status_detail")
public class SaasMemberStatusDetail {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 关联saas_member_status_change.id */
    private Long statusChangeId;

    /** 用户标识ID */
    private Integer userid;

    /** 操作类型（0：取消授权 1：暂停 2：恢复） */
    private Integer opttype;

    /** 变更后成员状态（0：取消授权 1：暂停 2：正常） */
    private Integer memberStatus;

    /** 创建时间 */
    private LocalDateTime createTime;
}
