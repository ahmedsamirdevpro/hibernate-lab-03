
package com.ahmedsamir.hibernate.lab03.dao;

import com.ahmedsamir.hibernate.lab03.entity.Account;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AccountDao {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Account account) {
        entityManager.persist(account);
    }

    public Optional<Account> findById(Long id) {
        return Optional.ofNullable(
                entityManager.find(Account.class, id)
        );
    }

    public List<Account> findAll() {
        return entityManager
                .createQuery("SELECT a FROM Account a", Account.class)
                .getResultList();
    }

    public void deleteById(Long id) {
        Account account = entityManager.find(Account.class, id);

        if (account != null) {
            entityManager.remove(account);
        }
    }

    public void updateOwner(Long id, String newOwner) {
        Account account = entityManager.find(Account.class, id);

        if (account != null) {
            account.setOwner(newOwner);
        }
    }

    public void flush() {
        entityManager.flush();
    }
}
