package com.jfeat.am.module.cinema.services.biz.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

@Data
public class AdvertingMaterialVO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long materialId;

    /**
     * 素材名称
     */
    private String materialName;

    /**
     * 素材 url
     */
    private String fileUrl;

    /**
     * 广告主素材云盘地址和密码
     */
    private String advertiserResourceUrl;

    private String advertiserResourcePassword;

    /**
     * 商务人员素材云盘地址和密码
     */
    private String assistantResourceUrl;

    private String assistantResourcePassword;

    private String note;

    @TableLogic
    private String delFlag;

}
