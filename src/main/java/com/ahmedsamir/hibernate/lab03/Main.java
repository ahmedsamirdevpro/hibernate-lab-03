
package com.ahmedsamir.hibernate.lab03;

import com.ahmedsamir.hibernate.lab03.config.AppConfig;
import com.ahmedsamir.hibernate.lab03.entity.Account;
import com.ahmedsamir.hibernate.lab03.service.AccountService;
import com.ahmedsamir.hibernate.lab03.service.PropagationDemoService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {

            AccountService service = context.getBean(AccountService.class);

            System.out.println("TEST 1: COMMIT");

            service.createAccount("Normal Account", new java.math.BigDecimal("1000.00"));

            printAccounts(service);

            System.out.println("TEST 2: RUNTIME ROLLBACK");

            try {
                service.createAccountAndRollback();
            } catch (RuntimeException ex) {
                System.out.println("Expected exception: " + ex.getMessage());
            }

            printAccounts(service);

            System.out.println("TEST 3: CHECKED EXCEPTION");

            try {
                service.createAccountWithCheckedException();
            } catch (Exception ex) {
                System.out.println("Expected exception: " + ex.getMessage());
            }

            printAccounts(service);

            System.out.println("TEST 4: ROLLBACK FOR ");

            try {
                service.createAccountWithRollbackFor();
            } catch (Exception ex) {
                System.out.println("Expected exception: " + ex.getMessage());
            }

            printAccounts(service);




//probgation
            PropagationDemoService propagationService = context.getBean(PropagationDemoService.class);

            System.out.println("TEST 5: REQUIRED");

            try {
                propagationService.testRequired();
            } catch (RuntimeException ex) {
                System.out.println(
                        "Expected exception: " + ex.getMessage()
                );
            }

            printAccounts(service);


            System.out.println("TEST 6: REQUIRES_NEW ");

            try {
                propagationService.testRequiresNew();
            } catch (RuntimeException ex) {
                System.out.println(
                        "Expected exception: " + ex.getMessage()
                );
            }

            printAccounts(service);
        }





    }

    private static void printAccounts(AccountService service) {
        List<Account> accounts = service.findAllAccounts();

        System.out.println("Accounts currently in database:");

        for (Account account : accounts) {
            System.out.println(account);
        }
    }
}
