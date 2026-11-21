package com.java.basics;

public class SecondMostRepeated {
public static void main(String[] args) {
        String str="aabbcccdddd";

        int max=0;
        int second=0;
        char ch=' ';

        for(int i=0;i<str.length();i++){
            int count=0;
            for(int j=0;j<str.length();j++){
                if (str.charAt(i)==str.charAt(j)){
                    count++;
                }
            }
            if(count>max){
                second=max;
                max=count;
            }
            else if(count>second && count<max){
                second=count;
                ch=str.charAt(i);
            }
        }
        System.out.println(ch+"(frequency: "+second + ")");
    }
}
