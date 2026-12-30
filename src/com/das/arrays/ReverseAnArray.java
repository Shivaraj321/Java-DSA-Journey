package com.das.arrays;
import java.util.*;
import java.util.Scanner;

public class ReverseAnArray {
	static int[] createArray() {
		 Scanner sc= new Scanner(System.in);
		 System.out.println("eneter the size of the Array:");
		 int size=sc.nextInt();
		 int[] a=new int[size];
		 for(int i=0;i<size;i++) {
			 System.out.println("enter the element :");
			 a[i]=sc.nextInt();
		 }
		 return a;
	 }
	 static int[] reversarray(int[] a) {
		 int i=0,j=a.length-1;
		 while(i<j) {
			 int temp=a[i];
			 a[i]=a[j];
			 a[j]=temp;
			 i++;
			 j--;
		 }
		 return a;
		 
	 }
public static void main(String[] args) {
	int a[]=createArray();
    //System.out.println(Arrays.toString(a));
	 reversarray(a); 
	 System.out.println(Arrays.toString(a));
    }
}
