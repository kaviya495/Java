package com.java.basics;
import java.util.Stack;

public class TextEditor{
	public static void main(String[] args){

        Stack<String> operations=new Stack<>();

        operations.push("Type Hello");
        operations.push("Change Font");
        operations.push("Make Bold");
        operations.push("Change Color");
        operations.push("Delete Text");

        System.out.println("All Operations: "+operations);
        System.out.println("Latest Operation: "+operations.peek());
        System.out.println("Undo Operation: "+operations.pop());
        System.out.println("After Undo: "+operations);
    }
}
