package org.example;

import java.math.BigDecimal;

import java.util.ArrayList;
import java.util.UUID;

public class SavingsAccount extends Account{

    private final static BigDecimal interestRate = BigDecimal.valueOf(0.5);
    private final static String FIAT_NAME = "GBP";
    private final static String FIAT_COUNTRY = "United Kingdom";
    private static final AccountType USER_ACCOUNT_TYPE = AccountType.SAVINGS;

    private BigDecimal accountBalance = new BigDecimal(0);


    public SavingsAccount(AccountOwner accountOwner ){
        super(String.valueOf(UUID.randomUUID()), USER_ACCOUNT_TYPE);
        owner = accountOwner;

        owner.setSavingsId(accountNumber);
        transactionsList = new ArrayList<>();

        currency = new FiatMoney(FIAT_NAME, FIAT_COUNTRY);
    }

    @Override
    double getBalance() {
        return accountBalance.doubleValue();
    }

    @Override
    void setAmount(BigDecimal valueExchanged, TransactionType transactionType) {
        if (TransactionType.DEPOSIT == transactionType){
           accountBalance =  accountBalance.add(valueExchanged);
        }else if(TransactionType.WITHDRAWAL == transactionType){
            accountBalance = accountBalance.subtract(valueExchanged);
        }

    }
}
