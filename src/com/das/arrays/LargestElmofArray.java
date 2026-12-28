//Write a Java program to find the largest element present in a given integer array.
package com.das.arrays;
import java.util.*;
public class LargestElmofArray {
	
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
	 static void findlaragestelement(int[] a) {
		 int i,max=Integer.MIN_VALUE;
		 if (a.length == 0) {
			    System.out.println("Array is empty");
			    return;
			}else {
		 for(i=0;i<a.length;i++) {
			 if(a[i]>max) {
				 max=a[i];
			 }
		 }
			}
		 System.out.println("The largest element is "+max);
	 }
public static void main(String[] args) {
	int a[]=createArray();
     //System.out.println(Arrays.toString(a));
	findlaragestelement( a);    
}
}
