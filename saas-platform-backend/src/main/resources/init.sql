-- 创建数据库（字符集utf8mb4，兼容特殊字符）
CREATE DATABASE IF NOT EXISTS saas_platform_db
DEFAULT CHARACTER SET utf8mb4
DEFAULT COLLATE utf8mb4_general_ci;

USE saas_platform_db;

-- 1. SaaS对接基础配置表（存储平台对接核心参数）
DROP TABLE IF EXISTS saas_config;
CREATE TABLE saas_config
(
    id                   BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    client_id            VARCHAR(64)  NOT NULL COMMENT '消费方公钥（SaaS平台提供）',
    client_key           VARCHAR(128) NOT NULL COMMENT '消费方私钥（加密存储，SaaS平台提供）',
    secret               VARCHAR(32)  NOT NULL COMMENT 'AES加密秘钥（SaaS平台提供）',
    iv                   VARCHAR(16)  NOT NULL COMMENT 'AES偏移量（AES-128-CBC要求16位）',
    redirect_uri         VARCHAR(255) NOT NULL COMMENT '授权回调地址（提供给SaaS平台）',
    token_expire         INT          NOT NULL DEFAULT 6 COMMENT 'access_token有效期（单位：小时，默认6小时）',
    refresh_token_expire INT          NOT NULL DEFAULT 90 COMMENT 'refresh_token有效期（单位：天，默认3个月）',
    retry_times          INT          NOT NULL DEFAULT 3 COMMENT '接口重发次数（默认3次）',
    retry_interval       INT          NOT NULL DEFAULT 60 COMMENT '接口重发间隔（单位：秒，默认60秒）',
    create_time          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '配置创建时间',
    update_time          DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '配置更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_client_id (client_id) COMMENT 'client_id唯一'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='SaaS对接基础配置表';

-- 2. OAuth2鉴权令牌表（存储SaaS1001接口返回的令牌信息）
DROP TABLE IF EXISTS saas_oauth_token;
CREATE TABLE saas_oauth_token
(
    id                  BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    uid                 INT          NOT NULL COMMENT '当前登录用户ID（SaaS返回的uid）',
    username            VARCHAR(128) NOT NULL COMMENT '当前登录用户名（SaaS返回的username）',
    access_token        VARCHAR(64)  NOT NULL COMMENT '访问令牌（调用API的凭据）',
    refresh_token       VARCHAR(64)  NOT NULL COMMENT '刷新令牌（access_token过期后使用）',
    expires             INT          NOT NULL COMMENT 'access_token有效时间（单位：小时）',
    refresh_expires     INT          NOT NULL DEFAULT 90 COMMENT 'refresh_token有效时间（单位：天）',
    create_time         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '令牌创建时间',
    expire_time         DATETIME     NOT NULL COMMENT 'access_token过期时间（create_time + expires小时）',
    refresh_expire_time DATETIME     NOT NULL COMMENT 'refresh_token过期时间（create_time + refresh_expires天）',
    status              TINYINT      NOT NULL DEFAULT 1 COMMENT '令牌状态（1：有效 2：已失效 3：已刷新）',
    PRIMARY KEY (id),
    UNIQUE KEY uk_access_token (access_token),
    UNIQUE KEY uk_refresh_token (refresh_token),
    KEY                 idx_uid (uid),
    KEY                 idx_expire_time (expire_time) COMMENT '用于清理过期令牌'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='OAuth2鉴权令牌表（SaaS1001接口关联）';

-- 3. 用户基本信息表（存储SaaS2001接口获取的用户信息）
DROP TABLE IF EXISTS saas_user_info;
CREATE TABLE saas_user_info
(
    id              BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    userid          INT          NOT NULL COMMENT '用户标识ID（SaaS返回的userid）',
    custid          INT          NOT NULL COMMENT '企业ID（SaaS返回的custid）',
    custcode        VARCHAR(32)  NOT NULL COMMENT '企业编码（SaaS返回的custcode）',
    custtype        TINYINT      NOT NULL COMMENT '客户类型（1：个人用户 2：企业用户）',
    status          TINYINT      NOT NULL COMMENT '用户状态（1：未激活 2：正常 3：挂起 4：已注销 5：非法 6：非法且挂起）',
    username        VARCHAR(32)  NOT NULL COMMENT '用户名（SaaS加密值，解密后存储）',
    useralias       VARCHAR(256)          DEFAULT '' COMMENT '用户中文姓名（SaaS加密值，解密后存储）',
    isadmin         TINYINT      NOT NULL DEFAULT 0 COMMENT '是否管理员（0：否 1：是）',
    enterprise      VARCHAR(255)          DEFAULT '' COMMENT '企业名称（企业用户必选，个人用户可选）',
    departments     VARCHAR(255)          DEFAULT '' COMMENT '企业部门ID（多个用,分割）',
    departmentnames VARCHAR(1000)         DEFAULT '' COMMENT '企业部门名称（多个用,分割）',
    mobile          VARCHAR(15)  NOT NULL COMMENT '用户手机号（SaaS加密值，解密后存储，用于短信通知）',
    email           VARCHAR(100) NOT NULL COMMENT '用户邮箱（SaaS加密值，解密后存储，用于通知）',
    position        VARCHAR(50)           DEFAULT '' COMMENT '职位',
    create_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间',
    update_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_userid (userid),
    KEY             idx_custid (custid),
    KEY             idx_custcode (custcode)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户基本信息表（SaaS2001接口关联）';

-- 4. 用户扩展信息表（存储SaaS2001接口的expandkeys扩展信息）
DROP TABLE IF EXISTS saas_user_expand;
CREATE TABLE saas_user_expand
(
    id          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    userid      INT          NOT NULL COMMENT '关联saas_user_info.userid',
    `key`       VARCHAR(100) NOT NULL COMMENT '扩展key（如headphoto：头像）',
    `value`     VARCHAR(500) NOT NULL COMMENT '扩展key对应的值',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_userid_key (userid, `key`),
    KEY         idx_userid (userid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户扩展信息表（SaaS2001接口扩展字段）';

-- 5. 企业业务表（SaaS0001接口：企业业务开通与变更）
DROP TABLE IF EXISTS saas_enterprise_business;
CREATE TABLE saas_enterprise_business
(
    id              BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    applyno         VARCHAR(64)  NOT NULL COMMENT '申请单号（格式：CIDC-O-[UUID]）',
    ecordercode     VARCHAR(32)  NOT NULL COMMENT '企业应用订单编码（SaaS返回）',
    opttype         TINYINT      NOT NULL COMMENT '操作类型（0：开通 1：变更 2：注销）',
    trial           TINYINT      NOT NULL DEFAULT 0 COMMENT '是否试用（0：否 1：是）',
    bossorderid     VARCHAR(32)           DEFAULT '' COMMENT 'BOSS系统订单ID',
    custid          INT          NOT NULL COMMENT '企业ID',
    custcode        VARCHAR(32)  NOT NULL COMMENT '企业编码',
    registersource  TINYINT      NOT NULL COMMENT '注册来源（1：BBOSS 2：自服务门户）',
    custtype        TINYINT      NOT NULL COMMENT '客户类型（1：个人 2：企业）',
    custname        VARCHAR(128) NOT NULL COMMENT '企业名称',
    userid          INT          NOT NULL COMMENT '用户ID',
    username        VARCHAR(32)  NOT NULL COMMENT '用户名',
    useralias       VARCHAR(64)           DEFAULT '' COMMENT '用户中文姓名',
    mobile          VARCHAR(15)  NOT NULL COMMENT '手机号',
    email           VARCHAR(100) NOT NULL COMMENT '邮箱',
    productcode     VARCHAR(32)  NOT NULL COMMENT '产品编码',
    begintime       BIGINT       NOT NULL COMMENT '开始时间（unix毫秒）',
    endtime         BIGINT       NOT NULL COMMENT '结束时间（unix毫秒）',
    authorizecode   VARCHAR(64)           DEFAULT '' COMMENT '授权码（开通成功后SaaS返回）',
    status          TINYINT      NOT NULL DEFAULT 0 COMMENT '状态（0：待处理 1：成功 2：失败）',
    error_msg       VARCHAR(512)          DEFAULT '' COMMENT '错误信息',
    create_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_applyno (applyno),
    KEY             idx_ecordercode (ecordercode),
    KEY             idx_custid (custid),
    KEY             idx_userid (userid),
    KEY             idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='企业业务表（SaaS0001接口）';

-- 6. 企业业务服务表（SaaS0001接口的服务详情）
DROP TABLE IF EXISTS saas_enterprise_service;
CREATE TABLE saas_enterprise_service
(
    id              BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    business_id     BIGINT UNSIGNED NOT NULL COMMENT '关联saas_enterprise_business.id',
    opttype         TINYINT      NOT NULL COMMENT '操作类型（0：开通 1：变更 2：注销）',
    code            VARCHAR(32)  NOT NULL COMMENT '服务编码',
    begintime       BIGINT       NOT NULL COMMENT '开始时间（unix毫秒）',
    endtime         BIGINT       NOT NULL COMMENT '结束时间（unix毫秒）',
    status          TINYINT      NOT NULL DEFAULT 0 COMMENT '状态',
    create_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    KEY             idx_business_id (business_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='企业业务服务表';

-- 7. 企业业务产品参数表
DROP TABLE IF EXISTS saas_enterprise_product_para;
CREATE TABLE saas_enterprise_product_para
(
    id          BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    business_id BIGINT UNSIGNED NOT NULL COMMENT '关联saas_enterprise_business.id',
    para_key    VARCHAR(64)  NOT NULL COMMENT '参数key',
    para_value  VARCHAR(512) NOT NULL COMMENT '参数value',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    KEY         idx_business_id (business_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='企业业务产品参数表';

-- 8. 带宽包业务表（SaaS0002接口）
DROP TABLE IF EXISTS saas_bandwidth_package;
CREATE TABLE saas_bandwidth_package
(
    id              BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    applyno         VARCHAR(64)  NOT NULL COMMENT '申请单号',
    ecordercode     VARCHAR(32)  NOT NULL COMMENT '企业应用订单编码',
    opttype         TINYINT      NOT NULL COMMENT '操作类型（0：开通 1：变更 2：注销）',
    custid          INT          NOT NULL COMMENT '企业ID',
    custcode        VARCHAR(32)  NOT NULL COMMENT '企业编码',
    productcode     VARCHAR(32)  NOT NULL COMMENT '产品编码',
    operatime       BIGINT       NOT NULL COMMENT '操作时间（unix毫秒）',
    effecttime      BIGINT       NOT NULL COMMENT '生效时间（unix毫秒）',
    status          TINYINT      NOT NULL DEFAULT 0 COMMENT '状态（0：待处理 1：成功 2：失败）',
    error_msg       VARCHAR(512)          DEFAULT '' COMMENT '错误信息',
    create_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_applyno (applyno),
    KEY             idx_ecordercode (ecordercode),
    KEY             idx_custid (custid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='带宽包业务表（SaaS0002接口）';

-- 9. 带宽包服务详情表
DROP TABLE IF EXISTS saas_bandwidth_service;
CREATE TABLE saas_bandwidth_service
(
    id            BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    package_id    BIGINT UNSIGNED NOT NULL COMMENT '关联saas_bandwidth_package.id',
    packagecode   VARCHAR(32)  NOT NULL COMMENT '服务包编码',
    bossorderid   VARCHAR(32)  NOT NULL COMMENT 'BOSS订单ID',
    status        TINYINT      NOT NULL DEFAULT 0 COMMENT '状态',
    create_time   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    KEY           idx_package_id (package_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='带宽包服务详情表';

-- 10. 成员业务表（SaaS0003接口：成员业务开通）
DROP TABLE IF EXISTS saas_member_business;
CREATE TABLE saas_member_business
(
    id              BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    applyno         VARCHAR(64)  NOT NULL COMMENT '申请单号',
    ecordercode     VARCHAR(32)  NOT NULL COMMENT '企业应用订单编码',
    opttype         TINYINT      NOT NULL COMMENT '操作类型（0：开通 1：变更 2：注销）',
    custid          INT          NOT NULL COMMENT '企业ID',
    custcode        VARCHAR(32)  NOT NULL COMMENT '企业编码',
    userid          INT          NOT NULL COMMENT '用户ID',
    username        VARCHAR(32)  NOT NULL COMMENT '用户名',
    productcode     VARCHAR(32)  NOT NULL COMMENT '产品编码',
    begintime       BIGINT       NOT NULL COMMENT '开始时间（unix毫秒）',
    endtime         BIGINT       NOT NULL COMMENT '结束时间（unix毫秒）',
    authorizecode   VARCHAR(64)           DEFAULT '' COMMENT '授权码',
    status          TINYINT      NOT NULL DEFAULT 0 COMMENT '状态',
    error_msg       VARCHAR(512)          DEFAULT '' COMMENT '错误信息',
    create_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_applyno (applyno),
    KEY             idx_custid (custid),
    KEY             idx_userid (userid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成员业务表（SaaS0003接口）';

-- 11. 成员业务服务表
DROP TABLE IF EXISTS saas_member_service;
CREATE TABLE saas_member_service
(
    id           BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    member_id    BIGINT UNSIGNED NOT NULL COMMENT '关联saas_member_business.id',
    opttype      TINYINT      NOT NULL COMMENT '操作类型',
    code         VARCHAR(32)  NOT NULL COMMENT '服务编码',
    begintime    BIGINT       NOT NULL COMMENT '开始时间',
    endtime      BIGINT       NOT NULL COMMENT '结束时间',
    status       TINYINT      NOT NULL DEFAULT 0 COMMENT '状态',
    create_time  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    KEY          idx_member_id (member_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成员业务服务表';

-- 12. 成员业务状态变更主表（SaaS0004接口）
DROP TABLE IF EXISTS saas_member_status_change;
CREATE TABLE saas_member_status_change
(
    id              BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    applyno         VARCHAR(64)  NOT NULL COMMENT '申请单号',
    ecordercode     VARCHAR(32)  NOT NULL COMMENT '企业应用订单编码',
    opttype         TINYINT      NOT NULL COMMENT '操作类型（0：取消授权 1：暂停 2：恢复）',
    custid          INT          NOT NULL COMMENT '企业ID',
    custcode        VARCHAR(32)  NOT NULL COMMENT '企业编码',
    productcode     VARCHAR(32)  NOT NULL COMMENT '产品编码',
    operatime       BIGINT       NOT NULL COMMENT '操作时间',
    status          TINYINT      NOT NULL DEFAULT 0 COMMENT '状态',
    error_msg       VARCHAR(512)          DEFAULT '' COMMENT '错误信息',
    create_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_applyno (applyno),
    KEY             idx_custid (custid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成员业务状态变更主表（SaaS0004接口）';

-- 13. 成员业务状态变更详情表
DROP TABLE IF EXISTS saas_member_status_detail;
CREATE TABLE saas_member_status_detail
(
    id               BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    status_change_id BIGINT UNSIGNED NOT NULL COMMENT '关联saas_member_status_change.id',
    userid           INT      NOT NULL COMMENT '用户标识ID',
    opttype          TINYINT  NOT NULL COMMENT '操作类型（0：取消授权 1：暂停 2：恢复）',
    member_status    TINYINT  NOT NULL COMMENT '变更后成员状态（0：取消授权 1：暂停 2：正常）',
    create_time      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_status_change_userid (status_change_id, userid),
    KEY              idx_userid (userid),
    KEY              idx_opttype (opttype)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成员业务状态变更详情表（SaaS0004接口）';

-- 14. 接口交互日志表（记录所有SaaS接口的请求/应答信息）
DROP TABLE IF EXISTS saas_interface_log;
CREATE TABLE saas_interface_log
(
    id             BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '自增ID',
    interface_code VARCHAR(16)  NOT NULL COMMENT '接口编码（SaaS1001/SaaS2001/SaaS0001-SaaS0004）',
    request_url    VARCHAR(512) NOT NULL COMMENT '接口请求地址',
    request_method VARCHAR(8)   NOT NULL COMMENT '请求方法（POST/GET）',
    timestamp      BIGINT       NOT NULL COMMENT '请求时间戳（unix毫秒）',
    sign           VARCHAR(32)  NOT NULL COMMENT '请求签名（MD5加密后32位）',
    request_body   TEXT          COMMENT '请求报文（JSON字符串）',
    response_body  TEXT                   COMMENT '应答报文（JSON字符串）',
    http_status    INT          NOT NULL COMMENT 'HTTP状态码（200/400/500等）',
    handle_time    BIGINT                DEFAULT 0 COMMENT '接口处理耗时（单位：毫秒）',
    error_code     INT                   DEFAULT 0 COMMENT '错误编码（接口返回的code，成功为0）',
    error_msg      VARCHAR(512)          DEFAULT '' COMMENT '错误信息（接口返回的msg）',
    create_time    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '日志创建时间',
    PRIMARY KEY (id),
    KEY            idx_interface_code (interface_code),
    KEY            idx_timestamp (timestamp),
    KEY            idx_create_time (create_time),
    KEY            idx_http_status (http_status),
    KEY            idx_error_code (error_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='SaaS接口交互日志表';

-- 初始化SaaS对接基础配置（示例数据，需替换为实际SaaS平台提供的参数）
INSERT INTO saas_config (client_id, client_key, secret, iv, redirect_uri)
VALUES ('123456',
        '72ff7f4e-9b2e-4b33-8232-07cb0d08bbf3',
        '1234567890abcdef1234567890abcdef',
        '1234567890abcdef',
        'https://your-app.com/saas/auth/callback');
