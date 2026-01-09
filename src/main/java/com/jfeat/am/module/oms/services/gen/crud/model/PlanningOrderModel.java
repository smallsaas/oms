package com.jfeat.am.module.oms.services.gen.crud.model;

import com.jfeat.am.module.oms.services.gen.persistence.model.OrderFile;
import com.jfeat.am.module.oms.services.gen.persistence.model.PlanningOrder;

import java.util.List;

/**
 * Created by Code generator on 2020-09-10
 */
public class PlanningOrderModel extends PlanningOrder {

    /**
     * 结案文件列表
     */
    private List<OrderFile> files;

    public List<OrderFile> getFiles() {
        return files;
    }

    public void setFiles(List<OrderFile> files) {
        this.files = files;
    }
}
