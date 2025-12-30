package com.oop.bank;

public class SavingAccount extends Account implements InterestBearing {
    @Override
    public void calculateInterestBearing() {

    }
    private double interestRate = 0.5;

    public SavingAccount(String accountNumber, String owner) {
        super(accountNumber,owner);

    }
    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {}

    public SavingAccount(String accountNumber, String owner, double interestRate) {
        super(accountNumber, owner);
        this.interestRate = interestRate;
    }

   @Override
   public void displayInfo(){
        super.displayInfo();
        System.out.println("interest rate is "+interestRate);
    }

    @Override
    public void withdraw(double amount){
        if(amount < getBalance()+ getBalance() * interestRate){
            setBalance(getBalance() - amount);
        }else  System.err.println("Insufficient funds!");
    }
}
