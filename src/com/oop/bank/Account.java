package com.oop.bank;

public abstract class Account {

    private String accountNumber;

    private String owner;

    private double balance = 0.0;

    protected Account(String accountNumber, String owner, double balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }
    // overloading de fontion ie def la eme focntion avec - ou + de param

    protected Account(String accountNumber, String owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
    }
    // methde print info
    public void displayInfo(){
        System.out.println("AccountNumber: "+accountNumber);
        System.out.println("Owner: "+owner);
        System.out.println("Balance: "+balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
        balance += amount;
    }
    public abstract void  withdraw(double amount);
}
