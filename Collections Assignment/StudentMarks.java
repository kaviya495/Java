package com.java.basics;
import java.util.ArrayList;

public class StudentMarks{
	public static void main(String[] args){
        ArrayList<Integer> marks=new ArrayList<>();

        marks.add(85);
        marks.add(90);
        marks.add(75);
        marks.add(90);
        marks.add(95);

        System.out.println("Student Marks: "+marks);

        System.out.println("Mark at index2: "+marks.get(2));
    }
}
