package com.jfeat.am.module.cinema.properties;

import com.jfeat.am.module.cinema.util.SmsBizUtil;
// import com.jfeat.config.SmsConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

/**
 * Created on 2020/9/29 12:13 下午.
 *
 * @author Wen Hao
 */
@Configuration
// @DependsOn("smsConfiguration")
public class SmsBizConfiguration {

    @Resource
    SmsBizProperties bizProperties;

//    @Resource
//    SmsConfiguration smsConfiguration;

    @PostConstruct
    public void initSmsBizUtil() {
        // smsConfiguration.setSmsUtilProperties();
        SmsBizUtil.init(bizProperties);
    }
}
