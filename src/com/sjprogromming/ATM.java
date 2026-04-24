package com.sjprogromming;

public class ATM {
    private double balance;
    private double depositeAmount;
    private double withdrawAmount;

    public ATM(){

    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public void setDepositeAmount(double depositeAmount){
        this.depositeAmount = depositeAmount;
    }

    public void setwithdrawAmount(double withdrawAmount){
        this.withdrawAmount = withdrawAmount;
    }

    public double getBalance(){
        return balance;
    }

    public double getDepositeAmount(){
        return depositeAmount;
    }

    public double getWithdrawAmount(){
        return withdrawAmount;
    }
}
