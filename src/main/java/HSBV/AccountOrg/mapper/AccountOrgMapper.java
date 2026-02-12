package HSBV.AccountOrg.mapper;

import HSBV.AccountOrg.dto.AccountOrgDto;
import HSBV.AccountOrg.entity.AccountOrg;

public class AccountOrgMapper {

    public static AccountOrgDto toAccountOrgDto(AccountOrg accountOrg) {
        return new AccountOrgDto(
                accountOrg.getId(),
                accountOrg.getFirstName(),
                accountOrg.getLastName(),
                accountOrg.getBalance()
        );
    }

    public static AccountOrg toAccountOrg(AccountOrgDto accountOrgDto) {
        return new AccountOrg(
                accountOrgDto.id(),
                accountOrgDto.firstName(),
                accountOrgDto.lastName(),
                accountOrgDto.balance()
        );
    }
}
