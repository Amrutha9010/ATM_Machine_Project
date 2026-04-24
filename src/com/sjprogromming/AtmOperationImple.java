package com.sjprogromming;
import java.util.*;

public class AtmOperationImple implements AtmOperationInterface {

    ATM atm = new ATM();

    List<String> miniStatement = new ArrayList<>();

    @Override
    public void viewBalance() {
        System.out.println("Available Balance : " + atm.getBalance());
    }

    @Override
    public void withdrawAmount(double withdrawAmount) {
        if (withdrawAmount % 500 == 0) {
            if (withdrawAmount <= atm.getBalance()) {
                miniStatement.add(withdrawAmount + " Amount Withdrawn");
                System.out.println("Collect the Cash " + withdrawAmount);
                atm.setBalance(atm.getBalance() - withdrawAmount);
                viewBalance();
            } else {
                System.out.println("Insufficient Balance !!");
            }
        } else {
            System.out.println("Please enter the amount in multiple of 500");
        }
    }

    @Override
    public void depositeAmount(double depositeAmount) {
        miniStatement.add(depositeAmount + " Amount Deposited");
        System.out.println(depositeAmount + " Deposited Successfully !!");
        atm.setBalance(atm.getBalance() + depositeAmount);
        viewBalance();
    }

    @Override
    public void viewMiniStatement() {
        System.out.println("----- Mini Statement -----");
        for (String s : miniStatement) {
            System.out.println(s);
        }
    }
}