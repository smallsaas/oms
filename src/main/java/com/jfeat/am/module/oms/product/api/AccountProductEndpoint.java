package com.jfeat.am.module.oms.product.api;


import com.jfeat.crud.base.annotation.BusinessLog;
import com.jfeat.crud.plus.META;
import com.jfeat.am.core.jwt.JWTKit;
import com.jfeat.am.module.oms.product.services.domain.service.AccountProductService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.dao.DuplicateKeyException;
import com.jfeat.am.module.oms.product.services.domain.dao.QueryAccountProductDao;
import com.jfeat.crud.base.tips.SuccessTip;
import com.jfeat.crud.base.tips.Tip;
import com.jfeat.crud.base.exception.BusinessCode;
import com.jfeat.crud.base.exception.BusinessException;

import java.math.BigDecimal;

import com.jfeat.am.module.oms.product.services.domain.model.AccountProductRecord;
import com.jfeat.am.module.oms.product.services.gen.persistence.model.AccountProduct;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;


/**
 * <p>
 * api
 * </p>
 *
 * @author Code generator
 * @since 2022-07-29
 */
@RestController

@Api("AccountProduct")
@RequestMapping("/api/adm/user/accountProducts")
public class AccountProductEndpoint {

    @Resource
    AccountProductService accountProductService;


    @Resource
    QueryAccountProductDao queryAccountProductDao;

    @BusinessLog(name = "AccountProduct", value = "create AccountProduct")
    @PostMapping
    @ApiOperation(value = "新建 AccountProduct", response = AccountProduct.class)
    public Tip createAccountProduct(@RequestBody AccountProduct entity) {

        Integer affected = 0;
        try {
            affected = accountProductService.createMaster(entity);

        } catch (DuplicateKeyException e) {
            throw new BusinessException(BusinessCode.DuplicateKey);
        }

        return SuccessTip.create(affected);
    }

    @GetMapping("/{id}")
    @ApiOperation(value = "查看 AccountProduct", response = AccountProduct.class)
    public Tip getAccountProduct(@PathVariable Long id) {
        return SuccessTip.create(accountProductService.queryMasterModel(queryAccountProductDao, id));
    }

    @BusinessLog(name = "AccountProduct", value = "update AccountProduct")
    @PutMapping("/{id}")
    @ApiOperation(value = "修改 AccountProduct", response = AccountProduct.class)
    public Tip updateAccountProduct(@PathVariable Long id, @RequestBody AccountProduct entity) {
        entity.setId(id);
        return SuccessTip.create(accountProductService.updateMaster(entity));
    }

    @BusinessLog(name = "AccountProduct", value = "delete AccountProduct")
    @DeleteMapping("/{id}")
    @ApiOperation("删除 AccountProduct")
    public Tip deleteAccountProduct(@PathVariable Long id) {
        return SuccessTip.create(accountProductService.deleteMaster(id));
    }

    @ApiOperation(value = "AccountProduct 列表信息", response = AccountProductRecord.class)
    @GetMapping
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNum", dataType = "Integer"),
            @ApiImplicitParam(name = "pageSize", dataType = "Integer"),
            @ApiImplicitParam(name = "search", dataType = "String"),
            @ApiImplicitParam(name = "id", dataType = "Long"),
            @ApiImplicitParam(name = "name", dataType = "String"),
            @ApiImplicitParam(name = "goodsId", dataType = "Long"),
            @ApiImplicitParam(name = "productId", dataType = "Long"),
            @ApiImplicitParam(name = "monthlyFee", dataType = "BigDecimal"),
            @ApiImplicitParam(name = "fullName", dataType = "String"),
            @ApiImplicitParam(name = "appid", dataType = "String"),
            @ApiImplicitParam(name = "orgId", dataType = "Long"),
            @ApiImplicitParam(name = "orderBy", dataType = "String"),
            @ApiImplicitParam(name = "sort", dataType = "String")
    })
    public Tip queryAccountProducts(Page<AccountProductRecord> page,
                                    @RequestParam(name = "pageNum", required = false, defaultValue = "1") Integer pageNum,
                                    @RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize,
                                    @RequestParam(name = "search", required = false) String search,
                                    @RequestParam(name = "id", required = false) Long id,

                                    @RequestParam(name = "name", required = false) String name,

                                    @RequestParam(name = "goodsId", required = false) Long goodsId,

                                    @RequestParam(name = "productId", required = false) Long productId,

                                    @RequestParam(name = "monthlyFee", required = false) BigDecimal monthlyFee,

                                    @RequestParam(name = "fullName", required = false) String fullName,

                                    @RequestParam(name = "appid", required = false) String appid,

                                    @RequestParam(name = "orgId", required = false) Long orgId,
                                    @RequestParam(name = "orderBy", required = false) String orderBy,
                                    @RequestParam(name = "sort", required = false) String sort) {

        if (orderBy != null && orderBy.length() > 0) {
            if (sort != null && sort.length() > 0) {
                String pattern = "(ASC|DESC|asc|desc)";
                if (!sort.matches(pattern)) {
                    throw new BusinessException(BusinessCode.BadRequest.getCode(), "sort must be ASC or DESC");//此处异常类型根据实际情况而定
                }
            } else {
                sort = "ASC";
            }
            orderBy = "`" + orderBy + "`" + " " + sort;
        }
        page.setCurrent(pageNum);
        page.setSize(pageSize);

        AccountProductRecord record = new AccountProductRecord();
        record.setId(id);
        record.setName(name);
        record.setGoodsId(goodsId);
        record.setProductId(productId);
        record.setMonthlyFee(monthlyFee);
        record.setFullName(fullName);
        record.setAppid(appid);
        if (META.enabledSaas()) {
            record.setOrgId(JWTKit.getOrgId());
        }


        List<AccountProductRecord> accountProductPage = queryAccountProductDao.findAccountProductPage(page, record, search, orderBy, null, null);

        page.setRecords(accountProductPage);

        return SuccessTip.create(page);
    }
}
