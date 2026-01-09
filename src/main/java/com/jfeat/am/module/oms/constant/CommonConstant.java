package com.jfeat.am.module.oms.constant;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;

public class CommonConstant {
    public static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final BigDecimal FIFTEEN_MILLION = new BigDecimal("15000000");
    public static final BigDecimal EIGHT_MILLION = new BigDecimal("8000000");
    public static final String ALARMED = "1";
    public static final String TO_BE_ALARMED = "0";
}
