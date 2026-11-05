package com.java.basics;

import java.util.Scanner;

public class ElectricityBill2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter units consumed: ");
        int units=sc.nextInt();

        double bill;

        if(units<0) 
        {
            System.out.println("Invalid");
        } 
        else if(units<=100)
        {
            bill=units*2;
            System.out.println("Electricity Bill: "+bill);
        } 
        else if(units<=200)
        {
            bill=(100*2)+(units-100)*3;
            System.out.println("Electricity Bill: "+bill);
        }
        else
        {
            bill=(100*2)+(100*3)+(units-200)*5;
            System.out.println("Electricity Bill: "+bill);
        }
        sc.close();
    }
}