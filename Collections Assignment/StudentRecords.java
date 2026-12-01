package com.java.basics;
import java.util.Vector;

public class StudentRecords{
	 public static void main(String[] args){
	        Vector<String> students=new Vector<>();

	        students.add("Arun");
	        students.add("Priya");
	        students.add("Kaviya");
	        students.add("Rahul");

	        System.out.println("Students:"+students);

	        students.add("Sneha");
	        System.out.println("After Adding:"+students);

	        students.remove("Rahul");
	        System.out.println("After Removing:"+students);
	    }
}
