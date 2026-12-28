package com.das.arrays;
import java.util.*;
public class ArrayBasics {
	public static void main(String[] args) {
//declaration  and initialization of Array
	int[] a= {10,20,30,40,50};
//creating array using new key word 
	int[] arr=new int[5];	
	Scanner sc=new Scanner(System.in);
	//read the array element from the user 
     for(int i=0;i<arr.length;i++) {
    	 System.out.println("enter the element: ");
    	 arr[i]=sc.nextInt();
     }
     //print the array elements
     for(int i=0;i<arr.length;i++) {
    	 System.out.print(arr[i]+" ");
     }
    }
}
