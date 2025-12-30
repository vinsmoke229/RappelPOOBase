package com.oop.bank;

public class CurrentAccount extends Account {
    public double overdraftLimit = 100;

    public CurrentAccount(String accountNumber, String owner) {
        super(accountNumber, owner);
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    public CurrentAccount(String accountNumber, String owner, double overdraftLimit) {
        super(accountNumber, owner);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Overdraft Limit: "+overdraftLimit);
    }
    @Override
    public void withdraw(double amount){
        if(amount < getBalance()+overdraftLimit){
            setBalance(getBalance()-amount);
    }else  System.err.println("Insufficient funds!");
    }

}
