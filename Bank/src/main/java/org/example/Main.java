package org.example;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        AccountOwner roger = new AccountOwner("Roger", "Stevens", LocalDate.of(1995, 8, 12));
        AccountOwner rachael = new AccountOwner("Roger", "Stevens", LocalDate.of(1995, 8, 12));
//
        Account rogersAccount = new SavingsAccount(roger);
        Account rachaelsAccount = new SavingsAccount(rachael);

        double rogersAccountBalance;

        rogersAccountBalance = rogersAccount.getBalance();
        System.out.println("Rogers Balance 1: " +rogersAccountBalance);
        rogersAccount.setAmount(BigDecimal.valueOf(100), TransactionType.DEPOSIT);
        rogersAccountBalance = rogersAccount.getBalance();
        System.out.println("Rogers Balance Initial Add: " + rogersAccountBalance);
        rogersAccount.setAmount(BigDecimal.valueOf(50), TransactionType.WITHDRAWAL);
        rogersAccountBalance = rogersAccount.getBalance();
        System.out.println("Rogers Balance Withdrawal : " + rogersAccountBalance);



        double rachaelsAccountBalance;

        rachaelsAccountBalance = rachaelsAccount.getBalance();
        System.out.println("Racahels Balance 1: " + rachaelsAccountBalance);
        rachaelsAccount.setAmount(BigDecimal.valueOf(80), TransactionType.DEPOSIT);
        rachaelsAccountBalance = rachaelsAccount.getBalance();
        System.out.println("Racahels Balance Initial Add: " + rachaelsAccountBalance);
        rachaelsAccount.setAmount(BigDecimal.valueOf(40), TransactionType.WITHDRAWAL);
        rachaelsAccountBalance = rachaelsAccount.getBalance();
        System.out.println("Racahels Balance Withdrawal : " + rachaelsAccountBalance);
    }
}