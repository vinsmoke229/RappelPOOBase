package com.oop.bank;

public class Main {
    public static void main(String[] args) {
//        Account account = new Account("1110", "John Doe");
//   account.deposit(1000);
//        account.withdraw(500);
//        account.displayInfo();
//        // overloading func
//        Account account1 = new Account("1110", "John");

        CurrentAccount currentAccount = new CurrentAccount("1234","kodjo");
        currentAccount.deposit(500);
        currentAccount.withdraw(600);
        currentAccount.displayInfo();

        SavingAccount savingAccount = new SavingAccount("1234","koffigan");
        savingAccount.deposit(200);
      savingAccount.withdraw(300);
        savingAccount.displayInfo();

    }

}