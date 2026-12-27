
package com.ahmedsamir.hibernate.lab03.service;

import com.ahmedsamir.hibernate.lab03.dao.AccountDao;
import com.ahmedsamir.hibernate.lab03.entity.Account;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransactionWorkerService {

    private final AccountDao accountDao;

    public TransactionWorkerService(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public void saveWithRequired() {
        accountDao.save(new Account("REQUIRED Inner Account", new BigDecimal("500.00")));
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveWithRequiresNew() {
        accountDao.save(new Account("REQUIRES_NEW Inner Account", new BigDecimal("600.00")));
    }
}
