package com.java.basics;
import java.util.HashMap;

public class EmployeeRecords{
	public static void main(String[] args){

        HashMap<Integer,String> emp=new HashMap<>();

        emp.put(101,"arun");
        emp.put(102,"priya");
        emp.put(103,"rahul");
        emp.put(104,"divya");
        emp.put(105,"kaviya");

        System.out.println("Employee Records: "+emp);
        emp.put(101,"navya");

        System.out.println("After Updating: "+emp);
    }
}
