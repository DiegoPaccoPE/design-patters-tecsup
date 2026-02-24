package org.diegopacco.designpatterns.factory;

public interface BankAccount {
    boolean supports(String bankCode);
    boolean validate(String cci);
}
