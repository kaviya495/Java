package com.java.basics;
import java.util.TreeMap;

public class StudentRecords1{
	 public static void main(String[] args){
	        TreeMap<Integer,String> students=new TreeMap<>();

	        students.put(105,"Arun");
	        students.put(102,"Priya");
	        students.put(104,"Rahul");
	        students.put(101,"Divya");
	        students.put(103,"Kaviya");

	        System.out.println("Student Records: "+students);
	        students.put(103,"navya");

	        System.out.println("After Updating: "+students);
	    }
}
