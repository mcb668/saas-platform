package com.saas.platform.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户扩展信息表
 */
@Data
@TableName("saas_user_expand")
public class SaasUserExpand {

    @TableId(type = IdType.AUTO)
    private Long id;

    /** 关联saas_user_info.userid */
    private Integer userid;

    /** 扩展key（如headphoto：头像） */
    private String key;

    /** 扩展key对应的值 */
    private String value;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;
}
