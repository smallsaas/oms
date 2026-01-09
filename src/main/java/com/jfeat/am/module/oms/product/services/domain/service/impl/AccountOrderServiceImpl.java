package com.jfeat.am.module.oms.product.services.domain.service.impl;

import com.jfeat.am.module.oms.product.services.domain.service.AccountOrderService;
import com.jfeat.am.module.oms.product.services.gen.crud.service.impl.CRUDAccountOrderServiceImpl;
import com.jfeat.am.module.oms.product.services.gen.persistence.dao.AccountOrderMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author admin
 * @since 2017-10-16
 */

@Service("accountOrderService")
public class AccountOrderServiceImpl extends CRUDAccountOrderServiceImpl implements AccountOrderService {

    protected final static Logger logger = LoggerFactory.getLogger(AccountOrderServiceImpl.class);


    @Override
    protected String entityName() {
        return "AccountOrder";
    }

    @Resource
    AccountOrderMapper  accountOrderMapper;

    //订单同步
    @Override
    public Integer synchronizationOrder(){
        logger.info("key:kkikxfhoiajsfjakljlnvvjalfd220");
        logger.info("=========================================开始同步订单=========================================");
        logger.info("time:{}",new Date());
        Integer effect = 0;

        logger.info("=========================================开始访问第三方获取订单=========================================");
        logger.info("time:{}",new Date());


        logger.info("=========================================同步=========================================");
        logger.info("time:{}",new Date());


        logger.info("=========================================同步订单结束=========================================");
        logger.info("time:{}",new Date());


        return effect;
    }





}
