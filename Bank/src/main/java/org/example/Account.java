package org.example;

import java.math.BigDecimal;
import java.util.List;

public abstract class Account{

    protected String accountNumber;
    protected AccountOwner owner;
    protected AccountType accountType;
    protected List<Transactions> transactionsList;
    protected FiatMoney currency;

    protected Account(String accountNumber, AccountType accountType){
        this.accountNumber = accountNumber;
        this.accountType = accountType;
    }

    abstract double getBalance();
    abstract void setAmount(BigDecimal paymentReceived, TransactionType transactionType);
}
