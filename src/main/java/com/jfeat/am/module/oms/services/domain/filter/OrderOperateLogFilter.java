package com.jfeat.am.module.oms.services.domain.filter;

import com.jfeat.am.module.oms.services.gen.persistence.model.OrderOperateLog;
import com.jfeat.crud.plus.CRUDFilter;


/**
 * Created by Code generator on 2020-09-22
 */
public class OrderOperateLogFilter implements CRUDFilter<OrderOperateLog> {

    private String[] ignoreFields = new String[]{};
    private String[] updateIgnoreFields = new String[]{};

    @Override
    public void filter(OrderOperateLog entity, boolean insertOrUpdate) {

        //if insertOrUpdate is true,means for insert, do this
        if (insertOrUpdate){

            //then insertOrUpdate is false,means for update,do this
        }else {

        }

    }

    @Override
    public String[] ignore(boolean retrieveOrUpdate) {
        //if retrieveOrUpdate is true,means for retrieve ,do this
        if (retrieveOrUpdate){
            return ignoreFields;
            //then retrieveOrUpdate  if false ,means for update,do this
        }else {
            return updateIgnoreFields;
        }
    }
}
