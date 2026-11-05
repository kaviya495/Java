package com.java.basics;

import java.util.Scanner;

public class LoginSystem
{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String crtPass="java123";
        int attempts=1;

        while(attempts<=3) 
        {
            System.out.print("Enter password: ");
            String password=sc.nextLine();

            if(password.equals(crtPass)){
                System.out.println("Login Successful");
                break;
            } 
            else 
            {
                System.out.println("Invalid Password");
            }
            attempts++;
        }

        if(attempts>3) 
        {
            System.out.println("Maximum attempts reached");
        }
        sc.close();
    }
}