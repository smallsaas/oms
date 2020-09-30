package com.jfeat.am.module.cinema.services.gen.persistence.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.AccessLevel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.FieldDefaults;

/**
 * Created on 2020/9/30 11:11 上午.
 * 销售/助理
 * @author Wen Hao
 */
@Data
@EqualsAndHashCode(callSuper = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@TableName("t_sys_user")
public class AssistantUser extends Model<AssistantUser> {

    @TableId(value = "id", type = IdType.AUTO)
    Long id;

    /**
     * 组织id
     */
    Long orgId;

    /**
     * 租户id
     */
    Long tenantOrgId;

    /**
     * 用户类型 平台或者用户
     */
    String bUserType;

    /**
     * 登陆账号
     */
    String account;

    /**
     * 头像
     */
    String avatar;

    /**
     * 名称
     */
    String name;

    /**
     * 邮箱
     */
    String email;

    /**
     * 手机
     */
    String phone;
}
