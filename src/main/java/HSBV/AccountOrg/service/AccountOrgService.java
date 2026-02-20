package HSBV.AccountOrg.service;

import HSBV.AccountOrg.dto.AccountOrgDto;

public interface AccountOrgService {

    AccountOrgDto createAccountOrg(AccountOrgDto accountOrgDto);

    AccountOrgDto getAccountDto(Long id);
}
