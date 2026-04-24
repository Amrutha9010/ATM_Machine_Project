package com.sjprogromming;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        AtmOperationInterface op = new AtmOperationImple();

        int atmnumber = 12345;
        int atmpin = 123;

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to ATM Machine !!!");
        System.out.println("Enter ATM Number : ");
        int num = sc.nextInt();
        System.out.println("Enter PIN : ");
        int pin = sc.nextInt();

        if(num == atmnumber && atmpin == pin){
            while(true) {
                System.out.println("1. View Available Balance\n 2. Withdraw Amount \n 3. Depost Amount \n 4. View Mini Statement \n 5. Exit");

                System.out.println("Enter Choice : ");

                int ch = sc.nextInt();

                if(ch == 1){
                    op.viewBalance();
                }
                else if(ch == 2){
                    System.out.println("Enter Amount to Withdraw : ");
                    double withdrawAmount = sc.nextDouble();
                    op.withdrawAmount(withdrawAmount);
                }
                else if(ch == 3){
                    System.out.println("Enter Amount to Deposit : ");
                    double depositAmount = sc.nextDouble();
                    op.depositeAmount(depositAmount);
                }
                else if(ch == 4){
                    op.viewMiniStatement();
                }
                else if(ch == 5){
                    System.out.println("Collect your ATM card\n Thank you for choosing our ATM Machine");
                    System.exit(0);
                }
                else{
                    System.out.println("Please enter correct choice");
                }
            }
        }
        else{
            System.out.println("Incorrect ATM Number or PIN");
            System.exit(0);
        }
    }
}
