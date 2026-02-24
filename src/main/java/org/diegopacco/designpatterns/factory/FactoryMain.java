package org.diegopacco.designpatterns.factory;

import org.diegopacco.designpatterns.factory.BankImpl.BancoBCP;
import org.diegopacco.designpatterns.factory.BankImpl.BancoInterbank;

public class FactoryMain {
    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName(BancoBCP.class.getName());
        Class.forName(BancoInterbank.class.getName());

        String cci = "003123456789";
        String bankCode = cci.substring(0, 3);

        BankAccount account = CuentasBancoFactory.generate(bankCode);

        account.validate(cci);
    }
}
