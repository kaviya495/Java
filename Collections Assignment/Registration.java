package com.java.basics;
import java.util.HashSet;

public class Registration{
public static void main(String[] args){
	        HashSet<String> emails=new HashSet<>();

	        emails.add("arun@gmail.com");
	        emails.add("priya@gmail.com");
	        emails.add("kaviya@gmail.com");
	        emails.add("rahul@gmail.com");

	        System.out.println("Registered mails: "+emails);

	        emails.add("arun@gmail.com");
	        System.out.println("After Duplicate Registration: "+emails);

	        System.out.println("Total Registrations: "+emails.size());
	    }
}
