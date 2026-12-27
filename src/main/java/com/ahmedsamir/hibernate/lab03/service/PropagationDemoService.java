
package com.ahmedsamir.hibernate.lab03.service;

import com.ahmedsamir.hibernate.lab03.dao.AccountDao;
import com.ahmedsamir.hibernate.lab03.entity.Account;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class PropagationDemoService {

    private final AccountDao accountDao;
    private final TransactionWorkerService workerService;

    public PropagationDemoService(AccountDao accountDao, TransactionWorkerService workerService) {
        this.accountDao = accountDao;
        this.workerService = workerService;
    }

    @Transactional
    public void testRequired() {

        accountDao.save(new Account("REQUIRED Outer Account", new BigDecimal("1000.00")));

        workerService.saveWithRequired();

        throw new IllegalStateException(
                "Force rollback for REQUIRED"
        );
    }

    @Transactional
    public void testRequiresNew() {

        accountDao.save(new Account("REQUIRES_NEW Outer Account", new BigDecimal("2000.00")));

        workerService.saveWithRequiresNew();

        throw new IllegalStateException("Force rollback for REQUIRES_NEW");
    }
}
