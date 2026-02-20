package HSBV.AccountOrg.controller;

import HSBV.AccountOrg.dto.AccountOrgDto;
import HSBV.AccountOrg.entity.AccountOrg;
import HSBV.AccountOrg.service.AccountOrgService;
import HSBV.AccountOrg.service.impl.AccountOrgServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accountOrg")
public class AccountOrgController {

    @Autowired
    AccountOrgService accountOrgService;

    @PostMapping
    public ResponseEntity<AccountOrgDto> createAccountOrg(
            @RequestBody AccountOrgDto accountOrgDto) {
    return new ResponseEntity<>(accountOrgService.createAccountOrg(accountOrgDto),HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountOrgDto> getAccountOrg(@PathVariable Long id){
        return ResponseEntity.ok(accountOrgService.getAccountDto(id));
    }
}
