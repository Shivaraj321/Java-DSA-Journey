package com.das.arrays;

import java.util.Scanner;

public class SecondlargestElement {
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
	 static void findSecendlaragestelement(int[] a) {
		 int i,max1=Integer.MIN_VALUE;
		 int max2=Integer.MIN_VALUE;
		 int found =0 ;
		 
		 if (a.length <2) {
			    System.out.println("no second largest element ");
			    return;
			}else {
		 for(i=0;i<a.length;i++) {
			 if(a[i]>max1) {
				 max2=max1;
				 max1=a[i];
				 found=1;
			 }
			 if(a[i]<max1&&a[i]>max2) {
				 max2=a[i];
				 found=1;
			 }
		 }
		 if(found==0) {
			 System.out.println("no second largest element  ");
		 }else {
			 System.out.println("The Second largest element is "+max2);
		 }
			}
		
	 }
public static void main(String[] args) {
	int a[]=createArray();
    //System.out.println(Arrays.toString(a));
	findSecendlaragestelement( a);   

     }
}
