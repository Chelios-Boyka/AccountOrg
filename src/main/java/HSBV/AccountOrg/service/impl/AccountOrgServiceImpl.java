package HSBV.AccountOrg.service.impl;

import HSBV.AccountOrg.dto.AccountOrgDto;
import HSBV.AccountOrg.entity.AccountOrg;
import HSBV.AccountOrg.mapper.AccountOrgMapper;
import HSBV.AccountOrg.repository.AccountOrgRepository;
import HSBV.AccountOrg.service.AccountOrgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountOrgServiceImpl implements AccountOrgService {

    @Autowired
    AccountOrgRepository accountOrgRepository;

    public AccountOrgDto createAccountOrg(AccountOrgDto accountOrgDto) {
        AccountOrg accountOrg = AccountOrgMapper.toAccountOrg(accountOrgDto);
        AccountOrg saved = accountOrgRepository.save(accountOrg);

        return AccountOrgMapper.toAccountOrgDto(saved);
    }

}
