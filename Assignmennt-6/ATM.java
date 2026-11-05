package com.java.basics;

import java.util.Scanner;

public class ATM{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int correctPin=1234;
        int balance=5000;

        System.out.print("Enter PIN: ");
        int pin=sc.nextInt();

        System.out.print("Enter withdrawal amount: ");
        int amt=sc.nextInt();

        if (pin!=correctPin) 
        {
            System.out.println("Incorrect PIN");
        }
        else if(amt<=0)
        {
            System.out.println("Invalid withdrawal amount");
        } 
        else if(amt>balance)
        {
            System.out.println("Insufficient Balance");
        } 
        else{
            balance=balance-amt;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: "+balance);
        }
        sc.close();
    }
}