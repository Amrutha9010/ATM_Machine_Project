package com.sjprogromming;
import java.util.*;

public class AtmOperationImple implements AtmOperationInterface{

    ATM atm = new ATM();

    Map<Double,String> minStmt = new HashMap<>();
    @Override
    public void viewBalance() {
        System.out.println("Available Balance : " + atm.getBalance());
    }

    @Override
    public void withdrawAmount(double withdrawAmount) {
        if(withdrawAmount%500 == 0) {
            if(withdrawAmount <= atm.getBalance()){
                minStmt.put(withdrawAmount, " Amount Withdrawn");
                System.out.println("Collect the Cash " + withdrawAmount);
                atm.setBalance(atm.getBalance() - withdrawAmount);
                viewBalance();
            }
            else{
                System.out.println("Insufficient Balance !!");
            }
        }
        else{
            System.out.println("Please enter the amount in multiple of 500");
        }
    }

    @Override
    public void depositeAmount(double depositeAmount) {
        minStmt.put(depositeAmount, " Amount Deposited");
        System.out.println(depositeAmount + " Deposited Successfully !!");
        atm.setBalance(atm.getBalance() + depositeAmount);
        viewBalance();
    }

    @Override
    public void viewMiniStatement() {
        for(Map.Entry<Double, String> m : minStmt.entrySet()){
            System.out.println(m.getKey() + "" + m.getValue());
        }
    }
}
