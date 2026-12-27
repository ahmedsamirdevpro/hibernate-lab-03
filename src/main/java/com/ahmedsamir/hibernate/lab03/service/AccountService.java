
package com.ahmedsamir.hibernate.lab03.service;

import com.ahmedsamir.hibernate.lab03.dao.AccountDao;
import com.ahmedsamir.hibernate.lab03.entity.Account;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {

    private final AccountDao accountDao;

    public AccountService(AccountDao accountDao) {
        this.accountDao = accountDao;
    }


    @Transactional
    public void createAccount(String owner, BigDecimal balance) {
        Account account = new Account(owner, balance);
        accountDao.save(account);
    }

    @Transactional
    public void createAccountAndRollback() {
        Account account = new Account("Rollback Runtime", new BigDecimal("100.00"));

        accountDao.save(account);
        accountDao.flush();

        throw new IllegalStateException("Testing automatic rollback");
    }

    @Transactional
    public void createAccountWithCheckedException() throws Exception {
        Account account = new Account("Checked Default", new BigDecimal("200.00"));

        accountDao.save(account);
        accountDao.flush();

        throw new Exception("Testing default checked exception behavior");
    }

    @Transactional(rollbackFor = Exception.class)
    public void createAccountWithRollbackFor() throws Exception {
        Account account = new Account("Checked Rollback", new BigDecimal("300.00"));

        accountDao.save(account);
        accountDao.flush();

        throw new Exception("Testing rollbackFor");
    }

    @Transactional(readOnly = true)
    public List<Account> findAllAccounts() {
        return accountDao.findAll();
    }
}
