package com.jfeat.am.module.cinema.util;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import lombok.experimental.UtilityClass;

/**
 * Created on 2020/9/18 11:25 上午.
 * 编号生成工具类
 * @author Wen Hao
 */
@UtilityClass
public class IdNumberUtil {

    private final Snowflake snowflake = IdUtil.createSnowflake(1, 1);

    /**
     * 获取唯一的编号
     */
    public String generateIdNumber() {
        return snowflake.nextIdStr();
    }

}
