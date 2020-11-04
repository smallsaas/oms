package com.jfeat.am.module.cinema.api.permission;
/**
 * Created by Code generator on 2020-09-10
 */
public class OrderTaskPermission {
    public static final String ORDERTASK_VIEW = "ordertask.view";
    public static final String ORDERTASK_NEW = "ordertask.new";
    public static final String ORDERTASK_EDIT = "ordertask.edit";
    public static final String ORDERTASK_DELETE = "ordertask.delete";

    // 下发子订单
    public static final String ORDERTASK_DELIVER = "ordertask.deliver";

    // 确认查收子订单
    public static final String ORDERTASK_CONFIRM = "ordertask.confirm";

    // 取消子订单
    public static final String ORDERTASK_CANCEL = "ordertask.cancel";

    // 上传子订单结案文件
    public static final String ORDERTASK_PROVIDE = "ordertask.provide";

    // 确认子订单结案
    public static final String ORDERTASK_VERIFY = "ordertask.verify";
}
