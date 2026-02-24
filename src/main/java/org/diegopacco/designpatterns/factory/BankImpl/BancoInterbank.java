package org.diegopacco.designpatterns.factory.BankImpl;

import org.diegopacco.designpatterns.factory.BankAccount;
import org.diegopacco.designpatterns.factory.CuentasBancoFactory;

public class BancoInterbank implements BankAccount {

    static {
        CuentasBancoFactory.register(new BancoInterbank());
    }

    private BancoInterbank() {}

    @Override
    public boolean supports(String bankCode) {
        return "003".equals(bankCode);
    }

    @Override
    public boolean validate(String cci) {
        System.out.println("Validando Interbank..." + cci);
        return true;
    }
}
