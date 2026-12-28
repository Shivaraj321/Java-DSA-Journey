package com.ds.searching;

import java.util.Scanner;

public class LinearSearch {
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
	static void Linearsearch(int[] a,int x) {
		int index=-1;
		for(int i=0;i<a.length;i++) {
			if(a[i]==x) {
				index=i;
				break;
			}
		  }
		if(index !=-1) {
			System.out.println("element is found at index "+index);
		}else {
			System.out.println("element not  found ");
		}
		 
	}
public static void main(String[] args) {
	int a[]=createArray();
	 Scanner sc= new Scanner(System.in);
	 System.out.println("eneter the searching element of the Array:");
    //System.out.println(Arrays.toString(a));
	 int x= sc.nextInt();
	 if(a.length==0) {
			System.out.println("Array is empty ");
		}else {
	   Linearsearch(a,x);
		}
}
}
