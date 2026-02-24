package org.diegopacco.designpatterns.factory.BankImpl;

import org.diegopacco.designpatterns.factory.BankAccount;
import org.diegopacco.designpatterns.factory.CuentasBancoFactory;

public class BancoBCP implements BankAccount {
    static {
        CuentasBancoFactory.register(new BancoBCP());
    }

    private BancoBCP() {}

    @Override
    public boolean supports(String bankCode) {
        return "002".equals(bankCode);
    }

    @Override
    public boolean validate(String cci) {
        System.out.println("Validando BCP..." + cci);
        return true;
    }
}
