package com.java.basics;

public class ZeroOnePattern {
	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {//outer loop-rows
			for(int j=1;j<=i;j++) {//inner loop-elements
					System.out.print((i+j)%2+" ");
			}
			System.out.println();
		}
	}
	}


