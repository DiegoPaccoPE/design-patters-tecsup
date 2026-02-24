package org.diegopacco.designpatterns.factory;

import java.util.ArrayList;
import java.util.List;

public class CuentasBancoFactory {

    private static final List<BankAccount> accounts = new ArrayList<>();

    public static void register(BankAccount account) {
        accounts.add(account);
    }

    public static BankAccount generate(String bankCode) {

        for (BankAccount account : accounts) {
            if (account.supports(bankCode)) {
                return account;
            }
        }

        throw new IllegalArgumentException("Bank not supported");
    }
}
