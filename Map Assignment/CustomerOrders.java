package com.java.basics;

import java.util.LinkedHashMap;

public class CustomerOrders{
	 public static void main(String[] args){
	        LinkedHashMap<Integer,String> orders=new LinkedHashMap<>();

	        orders.put(501,"Laptop");
	        orders.put(502,"Mobile");
	        orders.put(503,"Headphones");
	        orders.put(504,"Keyboard");
	        orders.put(505,"Mouse");

	        System.out.println("Customer Orders: "+orders);

	        orders.put(502,"Smartphone");
	        System.out.println("After Updating: "+orders);
	    }
}
