package com.mr360.inter;

import java.util.*;

public class array {

	public static void  main(String[]args) {
		Scanner sc =new Scanner(System.in);
		int[] number=new int[5];
		System.out.println("enter the array");
		for(int i=0;i<number.length;i++)
		{
			number[i]=sc.nextInt();
		}
		int[]res=takeArray(number);
		System.out.println(Arrays.toString(res));
	}
		public static int[] takeArray (int[] number)
		{
			for(int i=0; i<number.length;i++)
			{
				number[i]=number[i]*10;
			}
			return number;
		
		
	}
}
