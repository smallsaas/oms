package com.jfeat.am.module.cinema.services.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jfeat.am.module.cinema.services.domain.service.AssistantQueryService;
import com.jfeat.am.module.cinema.services.gen.persistence.dao.AssistantUserMapper;
import com.jfeat.am.module.cinema.services.gen.persistence.model.AssistantUser;
import org.springframework.stereotype.Service;

/**
 * Created on 2020/9/30 11:33 上午.
 *
 * @author Wen Hao
 */
@Service
public class AssistantQueryServiceImpl extends ServiceImpl<AssistantUserMapper, AssistantUser> implements AssistantQueryService {
}
