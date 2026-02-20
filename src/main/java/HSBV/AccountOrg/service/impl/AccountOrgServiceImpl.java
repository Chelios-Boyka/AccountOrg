package HSBV.AccountOrg.service.impl;

import HSBV.AccountOrg.dto.AccountOrgDto;
import HSBV.AccountOrg.entity.AccountOrg;
import HSBV.AccountOrg.mapper.AccountOrgMapper;
import HSBV.AccountOrg.repository.AccountOrgRepository;
import HSBV.AccountOrg.service.AccountOrgService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.logging.Logger;



@Slf4j
@Service
public class AccountOrgServiceImpl implements AccountOrgService {

    @Autowired
    AccountOrgRepository accountOrgRepository;

    private Logger logger = Logger.getLogger(AccountOrgServiceImpl.class.getName());

    public AccountOrgDto createAccountOrg(AccountOrgDto accountOrgDto) {
        AccountOrg accountOrg = AccountOrgMapper.toAccountOrg(accountOrgDto);
        AccountOrg saved = accountOrgRepository.save(accountOrg);

        logger.info("AccountOrg created");
        return AccountOrgMapper.toAccountOrgDto(saved);
    }

    @Override
    public AccountOrgDto getAccountDto(Long id) {
        AccountOrg accountOrg = accountOrgRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("NO encontrada, wey!")
                );
        logger.info("Getting an AccountOrg id: "+ accountOrg.getId());
        return AccountOrgMapper.toAccountOrgDto(accountOrg);
    }

}
